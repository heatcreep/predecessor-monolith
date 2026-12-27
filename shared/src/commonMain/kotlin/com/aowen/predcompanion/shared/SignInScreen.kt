package com.aowen.predcompanion.shared

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aowen.predcompanion.core.resources.Res
import com.aowen.predcompanion.core.resources.core_resources_app_name
import com.aowen.predcompanion.core.resources.core_resources_sign_in_button_text
import com.aowen.predcompanion.core.resources.core_resources_sign_in_cancelled
import com.aowen.predcompanion.core.resources.core_resources_sign_in_error
import com.aowen.predcompanion.core.resources.pred_background
import com.aowen.predcompanion.core.resources.predgg_icon_only
import com.aowen.predcompanion.ui.theme.WarmWhite
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

/**
 * The platform's way of signing in. Given somewhere to run the sign-in, it returns the action
 * for the sign-in button.
 */
typealias SignInLauncher = @Composable (finish: (suspend () -> Result<Unit>) -> Unit) -> () -> Unit

@Composable
internal fun SignInScreen(
    signInLauncher: SignInLauncher,
    viewModel: SignInViewModel = koinViewModel(),
) {
    val launchSignIn = signInLauncher(viewModel::signIn)
    val problem by viewModel.problem.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    val cancelledMessage = stringResource(Res.string.core_resources_sign_in_cancelled)
    val errorMessage = stringResource(Res.string.core_resources_sign_in_error)
    LaunchedEffect(problem) {
        val message = when (problem) {
            SignInProblem.Cancelled -> cancelledMessage
            SignInProblem.Failed -> errorMessage
            null -> return@LaunchedEffect
        }
        snackbarHostState.showSnackbar(message)
        viewModel.problemShown()
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(Res.drawable.pred_background),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                colorFilter = ColorFilter.tint(
                    color = Color.Black.copy(alpha = 0.5f),
                    blendMode = BlendMode.Darken
                ),
                contentDescription = null
            )
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = stringResource(Res.string.core_resources_app_name),
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = MaterialTheme.colorScheme.secondary,
                )
                Spacer(modifier = Modifier.size(32.dp))
                ElevatedButton(
                    onClick = launchSignIn,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.elevatedButtonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = WarmWhite
                    ),
                    contentPadding = PaddingValues(24.dp)
                ) {
                    Icon(
                        modifier = Modifier.size(36.dp),
                        tint = Color.Unspecified,
                        painter = painterResource(Res.drawable.predgg_icon_only),
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.size(12.dp))
                    Text(
                        text = stringResource(Res.string.core_resources_sign_in_button_text),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }
            }
        }
    }
}
