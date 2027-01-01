package com.aowen.predcompanion.core.data.repository.user

import com.aowen.predcompanion.core.data.model.asCurrentUser
import com.aowen.predcompanion.core.data.model.asEntity
import com.aowen.predcompanion.core.data.repository.user.UserState.SignedIn
import com.aowen.predcompanion.core.database.dao.CurrentUserDao
import com.aowen.predcompanion.core.data.repository.auth.AuthRepository
import com.aowen.predcompanion.core.model.data.CurrentUser
import com.aowen.predcompanion.core.network.PredGGNetworkDataSource
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

sealed interface UserState {
    data object Loading : UserState
    data class SignedIn(val currentUser: CurrentUser) : UserState
    data object SignedOut : UserState
    data class Error(val message: String) : UserState
}

interface UserRepository {

    val currentUserState: Flow<UserState>

    suspend fun fetchCurrentUser(): CurrentUser?

    suspend fun sync()

    suspend fun resetToSignedOut()

    suspend fun clearUser()
}

@OptIn(ExperimentalCoroutinesApi::class)
class OfflineFirstUserRepository(
    private val predGGNetwork: PredGGNetworkDataSource,
    private val currentUserDao: CurrentUserDao,
    private val authRepository: AuthRepository,
) : UserRepository {

    private val _currentUserState = MutableStateFlow<UserState>(UserState.Loading)
    override val currentUserState: Flow<UserState> = _currentUserState

    private val scope = CoroutineScope(Dispatchers.IO)

    // The saved user is shown straight away and refreshed once per launch
    private var refreshed = false

    init {
        combine(
            authRepository.isLoggedIn,
            currentUserDao.getCurrentUser(),
            ::Pair,
        ).onEach { (isLoggedIn, currentUser) ->
            when {
                !isLoggedIn -> _currentUserState.emit(UserState.SignedOut)
                currentUser != null -> {
                    _currentUserState.emit(SignedIn(currentUser.asCurrentUser()))
                    if (!refreshed) {
                        refreshed = true
                        scope.launch { sync() }
                    }
                }
                else -> {
                    refreshed = true
                    _currentUserState.emit(UserState.Loading)
                    sync()
                }
            }
        }.launchIn(scope)
    }

    override suspend fun fetchCurrentUser(): CurrentUser? {
        
        val data = predGGNetwork.getUser().data
        return data?.currentUser?.userFragment?.asCurrentUser()
    }

    /**
     * Refreshes the saved user. It never shows loading over a screen that is already up, and
     * without a user to show it ends on signed out.
     */
    override suspend fun sync() {
        if (!authRepository.isLoggedIn.first()) return
        try {
            val data = predGGNetwork.getUser().data
            val entity = data?.currentUser?.userFragment?.asEntity()
            if (entity != null) {
                currentUserDao.upsertCurrentUser(entity)
                return
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            // Keep any saved user
        }
        if (currentUserDao.getCurrentUser().first() == null) {
            _currentUserState.emit(UserState.SignedOut)
        }
    }

    override suspend fun resetToSignedOut() {
        _currentUserState.emit(UserState.SignedOut)
    }

    override suspend fun clearUser() {
        _currentUserState.emit(UserState.Loading)
        authRepository.signOut()
        currentUserDao.deleteCurrentUser()
        _currentUserState.emit(UserState.SignedOut)
    }
}
