package com.aowen.predcompanion.shared

import com.aowen.predcompanion.core.data.repository.auth.SignInCancelledException
import com.aowen.predcompanion.core.data.repository.user.UserState
import com.aowen.predcompanion.core.testing.fakes.repository.FakeUserRepository
import com.aowen.predcompanion.core.testing.util.MainDispatcherRule
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test

class SignInViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val users = FakeUserRepository()
    private val viewModel = SignInViewModel(users)

    @Test
    fun `a successful sign-in loads the user`() = runTest {
        viewModel.signIn { Result.success(Unit) }

        assertEquals(1, users.syncCount)
        assertNull(viewModel.problem.value)
    }

    @Test
    fun `cancelling returns to the sign-in screen and says so`() = runTest {
        viewModel.signIn { Result.failure(SignInCancelledException()) }

        assertEquals(UserState.SignedOut, users.currentUserState.first())
        assertEquals(SignInProblem.Cancelled, viewModel.problem.value)
        assertEquals(0, users.syncCount)
    }

    @Test
    fun `any other failure is reported as an error`() = runTest {
        viewModel.signIn { Result.failure(IllegalStateException("No token response")) }

        assertEquals(UserState.SignedOut, users.currentUserState.first())
        assertEquals(SignInProblem.Failed, viewModel.problem.value)
    }

    @Test
    fun `a problem is only reported once`() = runTest {
        viewModel.signIn { Result.failure(SignInCancelledException()) }
        viewModel.problemShown()

        assertNull(viewModel.problem.value)
    }
}
