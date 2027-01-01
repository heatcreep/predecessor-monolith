package com.aowen.predcompanion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.aowen.predcompanion.core.data.repository.auth.NewAuthRepository
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import com.aowen.predcompanion.core.datastore.ThemePreferences
import com.aowen.predcompanion.shared.PredCompanionApp
import com.aowen.predcompanion.ui.rememberAppAuthSignIn
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {

    private val userRepository: UserRepository by inject()
    private val authRepository: NewAuthRepository by inject()
    private val themePreferences: ThemePreferences by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            PredCompanionApp(userRepository, themePreferences) { finish ->
                rememberAppAuthSignIn(authRepository, finish)
            }
        }
    }
}
