package com.valer0ld.artistfinder.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.manager.AppSnackBarManager
import com.valer0ld.artistfinder.domain.repository.CurrentUserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

data class ProfileUIState(
    val userName: String = "",
    val avatarUrl: String? = null,
    val avatarLocal: String? = null,
    val basePicture: Int = R.drawable.webp_user_icon_black,
    val rating: Int = 1,
    val isLoading: Boolean = false,
    val error: Int? = null
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val currentUserRepository: CurrentUserRepository,
    private val snackBarManager: AppSnackBarManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUIState())
    val uiState : StateFlow<ProfileUIState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init{
        loadProfile()
    }

    fun loadProfile(){
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            _uiState.update { it.copy (isLoading = true, error = null)}
            try{
                currentUserRepository.observeUser().collect { user ->
                    if (user == null) return@collect

                    _uiState.update {
                        it.copy(
                            userName = user.userName,
                            avatarUrl = user.avatarUrl,
                            avatarLocal = user.avatarLocalFileName,
                            rating = user.bestRating,
                            isLoading = false
                        )
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception){
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = R.string.failed_to_load_profile
                    )
                }
            }
        }
    }

    fun retry(){
        loadProfile()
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

}