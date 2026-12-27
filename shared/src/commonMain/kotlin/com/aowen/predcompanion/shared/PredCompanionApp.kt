package com.aowen.predcompanion.shared

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import com.aowen.predcompanion.core.data.repository.user.UserState
import com.aowen.predcompanion.core.designsystem.MonolithTheme
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.core_resources_app_name
import com.aowen.predcompanion.core.resources.predgg_icon_only
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/** The app requires sign-in, so nothing else is shown or requested without it. */
@Composable
fun PredCompanionApp(userRepository: UserRepository) {
    val userState by userRepository.currentUserState.collectAsState(UserState.Loading)

    MonolithTheme {
        Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding),
                verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                if (userState == UserState.Loading) {
                    CircularProgressIndicator()
                } else {
                    SignInPlaceholder()
                }
            }
        }
    }
}

/** Stands in for the sign-in screen until iOS sign-in is built. */
@Composable
private fun SignInPlaceholder() {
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
    Button(onClick = {}, enabled = false) {
        Text("Sign-in isn't available on iOS yet")
    }
}
