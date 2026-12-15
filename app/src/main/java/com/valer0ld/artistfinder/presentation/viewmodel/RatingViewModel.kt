package com.valer0ld.artistfinder.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.manager.AppSnackBarManager
import com.valer0ld.artistfinder.domain.model.RatingPlayer
import com.valer0ld.artistfinder.domain.repository.CurrentUserRepository
import com.valer0ld.artistfinder.domain.repository.PublicUserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RatingUIState(
    val players: List<RatingPlayer> = emptyList(),
    val currentPlayer: RatingPlayer = RatingPlayer(-1, ""),
    val isLoading: Boolean = false,
    val error: Int? = null
)

@HiltViewModel
class RatingViewModel @Inject constructor(
    private val publicUserRepository: PublicUserRepository,
    private val currentUserRepository: CurrentUserRepository, // временно, пока нет бека, чтобы хотя бы один пользователь был в таблице
    private val snackBarManager: AppSnackBarManager
) : ViewModel() {
    private val _uiState = MutableStateFlow(RatingUIState())
    val uiState: StateFlow<RatingUIState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init{
        loadCurrentUser()
        loadRating()
    }

    fun loadCurrentUser(){ // загружаю текущего пользователя в таблицу, потому что пока не получаю из бека
        viewModelScope.launch {
            currentUserRepository.observeUser().collect { user ->
                if (user == null) return@collect

                publicUserRepository.refreshUsers(listOf(
                    RatingPlayer(
                        id = user.id,
                        username = user.userName,
                        pictureUrl = user.avatarUrl,
                        dailyGames = user.dailyGameEnds,
                        dailySteps = user.dailySteps,
                        dailyTime = user.dailyTime,
                        sumScore = user.dailySteps * 10 + user.dailyGameEnds + (user.dailyTime / 1000).toInt(),
                        place = user.currentRating
                    )
                ))
            }
        }
    }

    fun loadRating(){
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try{
                combine(
                    publicUserRepository.observeUser(),
                    publicUserRepository.observeUsers()
                ) { player, players ->
                    RatingUIState(
                        players = players ?: emptyList(),
                        currentPlayer = player ?: RatingPlayer(-1, "ошибка"),
                        isLoading = false
                    )
                }.collect{ state ->
                    _uiState.value = state
                }
            } catch (e: Exception){
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = R.string.failed_to_load_rating
                    )
                }
            }
        }
    }

    fun retry(){
        loadRating()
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