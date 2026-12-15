package com.valer0ld.artistfinder.presentation.viewmodel

import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.manager.AppSnackBarManager
import com.valer0ld.artistfinder.domain.model.AppLanguage
import com.valer0ld.artistfinder.domain.model.SettingId
import com.valer0ld.artistfinder.domain.repository.AuthRepository
import com.valer0ld.artistfinder.domain.repository.CurrentUserRepository
import com.valer0ld.artistfinder.domain.repository.GameListRepository
import com.valer0ld.artistfinder.domain.repository.PublicUserRepository
import com.valer0ld.artistfinder.domain.repository.SettingsRepository
import com.valer0ld.artistfinder.domain.validation.error_enums.ConfirmPasswordError
import com.valer0ld.artistfinder.domain.validation.error_enums.EmailError
import com.valer0ld.artistfinder.domain.validation.error_enums.PasswordError
import com.valer0ld.artistfinder.domain.validation.validators.validateConfirmPassword
import com.valer0ld.artistfinder.domain.validation.validators.validateEmail
import com.valer0ld.artistfinder.domain.validation.validators.validatePassword
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.Boolean
import kotlin.coroutines.cancellation.CancellationException

data class SettingsUIState(
    val values: Map<SettingId, Any?> = mapOf(
        SettingId.DARK_THEME to null,
        SettingId.LANGUAGE to null,
        SettingId.SHOW_IN_RATING to null,
        SettingId.EDIT_USERNAME to  "",
        SettingId.EDIT_EMAIL to "",
        SettingId.EDIT_PASSWORD to "",
        SettingId.CONFIRM_PASSWORD to ""
    ),
    val oldUserInfo: Map<SettingId, Any?> = mapOf(
        SettingId.EDIT_USERNAME to  "",
        SettingId.EDIT_EMAIL to "",
        SettingId.EDIT_PASSWORD to "",
        SettingId.CONFIRM_PASSWORD to ""
    ),
    val isEditingProfile: Boolean = false,
    val emailError: EmailError? = null,
    val passwordError: PasswordError? = null,
    val confirmPasswordError: ConfirmPasswordError? = null,
    val avatarUri: String? = null,
    val isLoading: Boolean = false,
    val error: Int? = null,
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val currentUserRepository: CurrentUserRepository,
    private val settingsRepository: SettingsRepository,
    private val gameListRepository: GameListRepository,
    private val publicUserRepository: PublicUserRepository,
    private val snackBarManager: AppSnackBarManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUIState())
    val uiState: StateFlow<SettingsUIState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init{
        loadSettings()
    }

    fun loadSettings(){
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            _uiState.update { it.copy (isLoading = true, error = null)}
            try{
                loadUserInfo()
                loadThemeMod()
                loadLanguage()
                loadShowInRating()
                _uiState.update { it.copy (isLoading = false)}
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception){
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = R.string.failed_to_load_settings
                    )
                }
            }
        }
    }

    fun retry(){
        loadSettings()
    }

    suspend fun showSnackBar(error: Int, onAction: ()->Unit){
        snackBarManager.show(
            message = error,
            onAction = onAction
        )
    }

    fun onErrorShown(){
        _uiState.update {
            it.copy(
                error = null
            )
        }
    }

    fun loadUserInfo(){
        viewModelScope.launch {
            currentUserRepository.observeUser().collect { user ->
                if (user == null) return@collect

                val newValues = mapOf(
                    SettingId.EDIT_USERNAME to  user.userName,
                    SettingId.EDIT_EMAIL to user.email,
                )

                _uiState.update { state ->
                    state.copy(
                        values = state.values + newValues,
                        oldUserInfo = state.oldUserInfo + newValues.filterKeys { it in state.oldUserInfo }
                    )
                }
            }
        }
    }

    fun loadThemeMod(){
        viewModelScope.launch {
            settingsRepository.isDarkTheme.collect { value ->
                if (value == null) return@collect

                _uiState.update { state ->
                    state.copy(
                        values = state.values + (SettingId.DARK_THEME to value)
                    )
                }
            }
        }
    }

    fun loadLanguage(){
        viewModelScope.launch {
            val language = settingsRepository.getLanguage()

            _uiState.update { state ->
                state.copy(
                    values = state.values + (SettingId.LANGUAGE to language)
                )
            }
        }
    }

    fun loadShowInRating(){
        viewModelScope.launch {
            settingsRepository.showInRating.collect { value ->
                _uiState.update { state ->
                    state.copy(
                        values =state.values + (SettingId.SHOW_IN_RATING to value)
                    )
                }
            }
        }
    }

    fun validateData(): Boolean{
        val state = _uiState.value

        var emailError: EmailError? = null
        var passwordError: PasswordError? = null
        var confirmPasswordError: ConfirmPasswordError? = null
        if(state.values[SettingId.EDIT_EMAIL] != state.oldUserInfo[SettingId.EDIT_EMAIL]){
            emailError = validateEmail(state.values[SettingId.EDIT_EMAIL] as String)
        }
        if((state.values[SettingId.EDIT_PASSWORD] != state.oldUserInfo[SettingId.EDIT_PASSWORD])
            || (state.values[SettingId.CONFIRM_PASSWORD] != state.oldUserInfo[SettingId.CONFIRM_PASSWORD])){
            passwordError = validatePassword(state.values[SettingId.EDIT_PASSWORD] as String)
            confirmPasswordError = validateConfirmPassword(state.values[SettingId.EDIT_PASSWORD] as String, state.values[SettingId.CONFIRM_PASSWORD] as String)
        }

        _uiState.update {
            it.copy(
                emailError = emailError,
                passwordError = passwordError,
                confirmPasswordError = confirmPasswordError
            )
        }

        return !(emailError != null || passwordError != null || confirmPasswordError != null)
    }

    fun onAvatarSelected(uri: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(avatarUri = uri) }
        }
    }

    suspend fun avatarSelect(){
        val avatarUri = _uiState.value.avatarUri
        if (avatarUri != null){
            try {
                currentUserRepository.updateAvatar(avatarUri)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("SettingsViewModel", "Ошибка сохранения аватара", e)
            } finally {
                _uiState.update { it.copy(avatarUri = null)}
            }
        }
    }

    fun onSettingAction(settingId: SettingId, value: Any? = null){
        when(settingId){
            SettingId.DARK_THEME -> {
                viewModelScope.launch {
                    settingsRepository.setTheme(value as Boolean)
                    _uiState.update {it.copy(values = it.values + (SettingId.DARK_THEME to value) )}
                }

            }
            SettingId.LANGUAGE -> {
                viewModelScope.launch {
                    val language = AppLanguage.entries.first{
                        it == value
                    }
                    settingsRepository.setLanguage(language)
                    _uiState.update {it.copy(values = it.values + (SettingId.LANGUAGE to value) )}
                }

            }
            SettingId.SHOW_IN_RATING -> {
                viewModelScope.launch {
                    settingsRepository.setShowInRating(value as Boolean)
                    _uiState.update {it.copy(values = it.values + (SettingId.SHOW_IN_RATING to value) )}
                }

            }
            SettingId.EDIT_PROFILE -> {
                _uiState.update { state ->
                    state.copy(
                    isEditingProfile = true,
                    )
                }
            }
            SettingId.QUIT_EDITING -> {
                _uiState.update { state ->
                    state.copy(
                        isEditingProfile = false,
                        values = state.values + state.oldUserInfo,
                        emailError = null,
                        passwordError = null,
                        confirmPasswordError = null
                    )
                }
            }
            SettingId.SAVE_PROFILE -> {

                viewModelScope.launch {
                    if (validateData()){
                        currentUserRepository.updateProfileInfo(
                            userName = _uiState.value.values[SettingId.EDIT_USERNAME] as String,
                            email = _uiState.value.values[SettingId.EDIT_EMAIL] as String
                        )
                        _uiState.update { state ->
                            state.copy(
                                isEditingProfile = false,
                                oldUserInfo = state.oldUserInfo + state.values.filterKeys { it in state.oldUserInfo.keys }
                            )
                        }

                        avatarSelect()
                    }
                }

            }
            SettingId.EDIT_USERNAME -> {  _uiState.update {it.copy(values = it.values + (SettingId.EDIT_USERNAME to value) )} }
            SettingId.EDIT_EMAIL -> {
                _uiState.update { state ->
                    state.copy(
                        values = state.values + (SettingId.EDIT_EMAIL to value),
                        emailError = if (state.emailError != null){
                            validateEmail(value as String)
                        } else {
                            null
                        }
                    )
                }
            }
            SettingId.EDIT_PASSWORD -> {
                _uiState.update { state ->
                    state.copy(
                        values = state.values + (SettingId.EDIT_PASSWORD to value),
                        passwordError = if (state.passwordError != null){
                            validatePassword(value as String)
                        } else {
                            null
                        }
                    )
                }
            }
            SettingId.CONFIRM_PASSWORD -> {
                _uiState.update { state ->
                    state.copy(
                        values = state.values + (SettingId.CONFIRM_PASSWORD to value),
                        confirmPasswordError = if (state.confirmPasswordError != null){
                            validateConfirmPassword(state.values[SettingId.EDIT_PASSWORD] as String, value as String)
                        } else {
                            null
                        }
                    )
                }
                _uiState.update {it.copy( )}
            }
            SettingId.LOGOUT -> {
                viewModelScope.launch {
                    gameListRepository.clearGameList()
                    currentUserRepository.clearUser()
                    publicUserRepository.clear()
                    authRepository.logout()
                }
            }
            SettingId.DELETE_ACCOUNT -> {
                viewModelScope.launch {
                    gameListRepository.clearGameList()
                    currentUserRepository.clearUser()
                    publicUserRepository.clear()
                    authRepository.logout()
                }
            }
            else -> {}
        }
    }
}