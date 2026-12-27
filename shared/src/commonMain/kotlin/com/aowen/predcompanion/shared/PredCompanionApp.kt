package com.aowen.predcompanion.shared

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import com.aowen.predcompanion.core.data.repository.user.UserState
import com.aowen.predcompanion.core.datastore.Theme
import com.aowen.predcompanion.core.datastore.ThemePreferences
import com.aowen.predcompanion.core.designsystem.MonolithTheme
import com.aowen.predcompanion.core.ui.components.FullScreenLoadingIndicator

/** The app on every platform. It requires sign-in: nothing else is shown without it. */
@Composable
fun PredCompanionApp(
    userRepository: UserRepository,
    themePreferences: ThemePreferences,
    signInLauncher: SignInLauncher,
) {
    val userState by userRepository.currentUserState.collectAsState(UserState.Loading)
    val savedTheme by themePreferences.theme.collectAsState(Theme.SYSTEM)

    MonolithTheme(localTheme = appTheme(userState, savedTheme)) {
        Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
            when (userState) {
                is UserState.Loading -> FullScreenLoadingIndicator()
                is UserState.SignedIn -> SignedInApp()
                else -> SignInScreen(signInLauncher)
            }
        }
    }
}

/** The sign-in screen has a dark picture behind it, so it uses the dark colors whatever is saved. */
internal fun appTheme(userState: UserState, savedTheme: Theme): Theme = when (userState) {
    is UserState.SignedOut, is UserState.Error -> Theme.DARK
    is UserState.Loading, is UserState.SignedIn -> savedTheme
}
