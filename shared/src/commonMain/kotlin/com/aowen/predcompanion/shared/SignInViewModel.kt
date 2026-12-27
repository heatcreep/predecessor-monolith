package com.aowen.predcompanion.shared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aowen.predcompanion.core.data.repository.auth.SignInCancelledException
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class SignInProblem { Cancelled, Failed }

class SignInViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _problem = MutableStateFlow<SignInProblem?>(null)
    val problem: StateFlow<SignInProblem?> = _problem.asStateFlow()

    /** [complete] is the platform's sign-in. It runs here so leaving the screen cannot cancel it. */
    fun signIn(complete: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _problem.value = null
            complete()
                .onSuccess { userRepository.sync() }
                .onFailure {
                    userRepository.resetToSignedOut()
                    _problem.value =
                        if (it is SignInCancelledException) SignInProblem.Cancelled else SignInProblem.Failed
                }
        }
    }

    fun problemShown() {
        _problem.value = null
    }
}
