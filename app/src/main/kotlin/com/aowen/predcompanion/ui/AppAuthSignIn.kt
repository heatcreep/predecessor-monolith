package com.aowen.predcompanion.ui

import android.app.Activity.RESULT_CANCELED
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.aowen.predcompanion.core.data.repository.auth.NewAuthRepository
import com.aowen.predcompanion.core.data.repository.auth.SignInCancelledException

/** Signs in through AppAuth, which answers with an activity result. */
@Composable
fun rememberAppAuthSignIn(
    authRepository: NewAuthRepository,
    finish: (suspend () -> Result<Unit>) -> Unit,
): () -> Unit {
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val data = result.data
        finish {
            when {
                result.resultCode == RESULT_CANCELED -> Result.failure(SignInCancelledException())
                data != null -> authRepository.onLoginResult(data)
                else -> Result.failure(IllegalStateException("No auth response"))
            }
        }
    }
    return remember(launcher, authRepository) { { launcher.launch(authRepository.loginIntent()) } }
}
