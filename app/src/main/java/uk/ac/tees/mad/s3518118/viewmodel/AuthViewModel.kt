package uk.ac.tees.mad.s3518118.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.s3518118.data.repository.AuthRepository
import javax.inject.Inject

data class AuthState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        checkAuthStatus()
    }

    private fun checkAuthStatus() {
        _authState.value = _authState.value.copy(
            isAuthenticated = authRepository.isUserLoggedIn()
        )
    }

    fun signUp(email: String, password: String, displayName: String) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, error = null)
            
            val result = authRepository.signUp(email, password, displayName)
            
            _authState.value = if (result.isSuccess) {
                _authState.value.copy(
                    isLoading = false,
                    isAuthenticated = true,
                    successMessage = "Account created successfully!"
                )
            } else {
                _authState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Sign up failed"
                )
            }
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, error = null)
            
            val result = authRepository.signIn(email, password)
            
            _authState.value = if (result.isSuccess) {
                _authState.value.copy(
                    isLoading = false,
                    isAuthenticated = true,
                    successMessage = "Welcome back!"
                )
            } else {
                _authState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Sign in failed"
                )
            }
        }
    }

    fun signInWithGoogle(idToken: String) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, error = null)
            
            val result = authRepository.signInWithGoogle(idToken)
            
            _authState.value = if (result.isSuccess) {
                _authState.value.copy(
                    isLoading = false,
                    isAuthenticated = true,
                    successMessage = "Signed in with Google!"
                )
            } else {
                _authState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Google sign in failed"
                )
            }
        }
    }

    fun signOut() {
        authRepository.signOut()
        _authState.value = AuthState(isAuthenticated = false)
    }

    fun resetPassword(email: String) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, error = null)
            
            val result = authRepository.resetPassword(email)
            
            _authState.value = if (result.isSuccess) {
                _authState.value.copy(
                    isLoading = false,
                    successMessage = "Password reset email sent!"
                )
            } else {
                _authState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message ?: "Password reset failed"
                )
            }
        }
    }

    fun clearError() {
        _authState.value = _authState.value.copy(error = null)
    }

    fun clearSuccessMessage() {
        _authState.value = _authState.value.copy(successMessage = null)
    }
}
