package com.aowen.predcompanion.shared

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.aowen.predcompanion.core.data.repository.auth.BrowserAuthRepository
import com.aowen.predcompanion.core.data.repository.auth.SignInCancelledException
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import com.aowen.predcompanion.core.data.repository.user.UserState
import com.aowen.predcompanion.core.designsystem.MonolithTheme
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.core_resources_app_name
import com.aowen.predcompanion.core.resources.predgg_icon_only
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/** The app requires sign-in, so nothing else is shown or requested without it. */
@Composable
fun PredCompanionApp(userRepository: UserRepository, authRepository: BrowserAuthRepository) {
    val userState by userRepository.currentUserState.collectAsState(UserState.Loading)
    val scope = rememberCoroutineScope()
    var signInError by remember { mutableStateOf<String?>(null) }

    MonolithTheme {
        Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding),
                verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                when (val state = userState) {
                    UserState.Loading -> CircularProgressIndicator()
                    is UserState.SignedIn -> SignedInPlaceholder(
                        userName = state.currentUser.name,
                        onSignOut = { scope.launch { userRepository.clearUser() } },
                    )
                    else -> SignIn(
                        errorMessage = signInError,
                        onSignIn = {
                            scope.launch {
                                signInError = null
                                authRepository.signIn()
                                    .onSuccess { userRepository.sync() }
                                    .onFailure {
                                        if (it !is SignInCancelledException) signInError = it.message
                                    }
                            }
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun SignIn(errorMessage: String?, onSignIn: () -> Unit) {
    Image(
        painter = painterResource(Res.drawable.predgg_icon_only),
        contentDescription = null,
        modifier = Modifier.size(96.dp),
    )
    Text(
        text = stringResource(Res.string.core_resources_app_name),
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.secondary,
    )
    Button(
        onClick = onSignIn,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
    ) {
        Text("Sign in to Pred.gg")
    }
    errorMessage?.let {
        Text(
            text = it,
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp),
        )
    }
}

/** Stands in for the app until its screens are ported. */
@Composable
private fun SignedInPlaceholder(userName: String, onSignOut: () -> Unit) {
    Text(
        text = "Signed in as $userName",
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.secondary,
    )
    TextButton(onClick = onSignOut) {
        Text("Sign out", color = MaterialTheme.colorScheme.secondary)
    }
}
