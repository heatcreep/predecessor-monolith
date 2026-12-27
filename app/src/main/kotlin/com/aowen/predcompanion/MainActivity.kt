package com.aowen.predcompanion

import com.aowen.predcompanion.shared.AppDataState
import com.aowen.predcompanion.shared.AppDataViewModel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.aowen.predcompanion.core.data.repository.auth.NewAuthRepository
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import com.aowen.predcompanion.core.data.repository.user.UserState
import com.aowen.predcompanion.core.datastore.Theme
import com.aowen.predcompanion.core.datastore.ThemePreferences
import com.aowen.predcompanion.core.designsystem.MonolithTheme
import com.aowen.predcompanion.core.ui.utils.LocalMarkupImageAltText
import com.aowen.predcompanion.core.ui.utils.LocalMarkupStyles
import com.aowen.predcompanion.core.ui.utils.rememberMarkupImageAltText
import com.aowen.predcompanion.core.ui.utils.rememberMarkupStyles
import com.aowen.predcompanion.ui.MonolithApp
import com.aowen.predcompanion.ui.SignInScreen
import com.aowen.predcompanion.ui.components.FullScreenErrorWithRetry
import com.aowen.predcompanion.core.ui.components.FullScreenLoadingIndicator
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val userRepository: UserRepository by inject()
    private val newAuthRepository: NewAuthRepository by inject()
    private val themePreferences: ThemePreferences by inject()
    private val viewModel: AppDataViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        lifecycleScope.launch { userRepository.sync() }

        setContent {
            val localTheme by themePreferences.theme.collectAsStateWithLifecycle(initialValue = Theme.SYSTEM)
            val userState by userRepository.currentUserState.collectAsStateWithLifecycle(initialValue = UserState.Loading)
            val appDataState by viewModel.appDataState.collectAsStateWithLifecycle()
            MonolithTheme(localTheme = localTheme) {
                CompositionLocalProvider(
                    LocalMarkupStyles provides rememberMarkupStyles(),
                    LocalMarkupImageAltText provides rememberMarkupImageAltText()
                ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    when (userState) {
                        is UserState.Loading -> {
                            FullScreenLoadingIndicator()
                        }

                        is UserState.SignedOut, is UserState.Error -> {
                            SignInScreen(
                                onLoginIntent = { newAuthRepository.loginIntent() },
                                onLoginResult = { data ->
                                    lifecycleScope.launch {
                                        newAuthRepository.onLoginResult(data)
                                        userRepository.sync()
                                    }
                                },
                                onLoginCancelled = {
                                    lifecycleScope.launch {
                                        userRepository.resetToSignedOut()
                                    }
                                }
                            )
                        }

                        is UserState.SignedIn -> {
                            LaunchedEffect(Unit) {
                                if (appDataState !is AppDataState.Ready) {
                                    viewModel.loadAppData()
                                }
                            }
                            when (appDataState) {
                                is AppDataState.Loading -> {
                                    FullScreenLoadingIndicator(
                                        loadingText = (appDataState as AppDataState.Loading).message
                                    )
                                }

                                is AppDataState.Error -> {
                                    FullScreenErrorWithRetry(
                                        errorMessage = (appDataState as AppDataState.Error).message,
                                        onRetry = viewModel::loadAppData
                                    )
                                }

                                is AppDataState.Ready -> {
                                    MonolithApp()
                                }
                            }
                        }
                    }
                }
                }
            }
        }
    }
}
