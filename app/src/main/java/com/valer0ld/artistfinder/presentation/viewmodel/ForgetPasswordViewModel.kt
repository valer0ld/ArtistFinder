package com.valer0ld.artistfinder.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valer0ld.artistfinder.domain.model.CurrentUser
import com.valer0ld.artistfinder.domain.repository.AuthRepository
import com.valer0ld.artistfinder.domain.repository.CurrentUserRepository
import com.valer0ld.artistfinder.domain.repository.PasswordRecoveryRepository
import com.valer0ld.artistfinder.domain.validation.error_enums.CodeError
import com.valer0ld.artistfinder.domain.validation.error_enums.ConfirmPasswordError
import com.valer0ld.artistfinder.domain.validation.error_enums.EmailError
import com.valer0ld.artistfinder.domain.validation.error_enums.PasswordError
import com.valer0ld.artistfinder.domain.validation.validators.validateCode
import com.valer0ld.artistfinder.domain.validation.validators.validateConfirmPassword
import com.valer0ld.artistfinder.domain.validation.validators.validateEmail
import com.valer0ld.artistfinder.domain.validation.validators.validatePassword
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


data class ForgetPasswordUIState(
    val email: String = "",
    val emailError: EmailError? = null,

    val code: String = "",
    val codeError: CodeError? = null,
    val isCodeSent: Boolean = false,

    val newPassword: String = "",
    val newPasswordError: PasswordError? = null,

    val confirmPassword: String = "",
    val confirmPasswordError: ConfirmPasswordError? = null,

    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)


@HiltViewModel
class ForgetPasswordViewModel @Inject constructor(
    private val passwordRecoveryRepository: PasswordRecoveryRepository,
    private val authRepository: AuthRepository,
    private val currentUserRepository: CurrentUserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ForgetPasswordUIState())
    val uiState: StateFlow<ForgetPasswordUIState> = _uiState.asStateFlow()


    fun validateEmail() : Boolean{
        val emailError = validateEmail(_uiState.value.email)

        _uiState.update {
            it.copy(
                emailError = emailError
            )
        }

        return emailError == null
    }

    suspend fun validateCode() : Boolean{
        val state = _uiState.value

        val codeError = validateCode(state.code, passwordRecoveryRepository.verifyCode(state.email, state.code))

        _uiState.update {
            it.copy(
                codeError = codeError
            )
        }

        return codeError == null
    }

    fun validatePasswords() : Boolean {
        val state = _uiState.value

        val passwordError = validatePassword(state.newPassword)
        val confirmPasswordError = validateConfirmPassword(state.newPassword, state.confirmPassword)

        _uiState.update {
            it.copy(
                newPasswordError = passwordError,
                confirmPasswordError = confirmPasswordError
            )
        }

        return passwordError == null && confirmPasswordError == null
    }

    fun onEmailChange(value: String){
        _uiState.update { state ->
            state.copy(
                email = value,
                emailError = if (state.emailError != null){
                    validateEmail(value)
                } else {
                    null
                },
                isCodeSent = false
            )
        }
    }

    fun onCodeChange(value: String){
        viewModelScope.launch {
            _uiState.update{ state ->
                state.copy(
                    code = value,
                    codeError = null
                )
            }
        }
    }

    fun onPasswordChange(value: String){
        _uiState.update { state ->
            state.copy(
                newPassword = value,
                newPasswordError = if (state.newPasswordError != null){
                    validatePassword(value)
                } else {
                    null
                }
            )
        }
    }

    fun onRepeatPasswordChange(value: String){
        _uiState.update { state ->
            state.copy(
                confirmPassword = value,
                confirmPasswordError = if (state.confirmPasswordError != null){
                    validateConfirmPassword(state.newPassword, value)
                } else {
                    null
                }
            )
        }
    }

    fun requestCode(){
        viewModelScope.launch{
            if(validateEmail()){
                passwordRecoveryRepository.sendCode(_uiState.value.email)
                _uiState.update { it.copy( isCodeSent = true ) }
            }
        }
    }

    fun resetPassword(){
        viewModelScope.launch {
            if (validatePasswords()){
                runCatching {
                    passwordRecoveryRepository.resetPassword(_uiState.value.email, _uiState.value.newPassword)
                }.onSuccess {
                    _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                    login()
                }.onFailure { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message) }
                }
            }

        }
    }

    suspend fun login(){
        // где-то тут нужно обратиться к серверу и узнать, если ли такой аккаунт и соответствует ли пароль, после чего еще раз обновить состояние ошибок
        val (token, userID) = authRepository.createToken(_uiState.value.email, _uiState.value.newPassword)

        authRepository.saveUserToken(token, userID)
        // по полученному id, получаю из API user сейчас это будет затычка
        val tempUser = CurrentUser(
            id = userID,
            userName = "valera",
            email = "valer@mail.ru",
            avatarUrl = "",
            avatarLocalFileName = "",
            gameStarts = 0,
            gameEnds = 0,
            totalTime = 0,
            totalSteps = 0,
            bestRating = 0
        )
        currentUserRepository.upsertUser(tempUser)
    }
}