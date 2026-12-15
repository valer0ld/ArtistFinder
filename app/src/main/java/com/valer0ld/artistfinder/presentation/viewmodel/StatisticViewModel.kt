package com.valer0ld.artistfinder.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.manager.AppSnackBarManager
import com.valer0ld.artistfinder.domain.model.UserStatistic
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

data class StatisticUIState(
    val userStats: UserStatistic = UserStatistic(
    gameStarts = null,
    gameEnds = null,
    totalTime = null,
    totalSteps = null,
    dailyGameStarts = null,
    dailyGameEnds = null,
    dailyTime = null,
    dailySteps = null,
    bestRating = null
    ),
    val isLoading: Boolean = false,
    val error: Int? = null
)

@HiltViewModel
class StatisticViewModel @Inject constructor(
    private val currentUserRepository: CurrentUserRepository,
    private val snackBarManager: AppSnackBarManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatisticUIState())
    val uiState: StateFlow<StatisticUIState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        loadStats()
    }

    fun loadStats(){
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            _uiState.update { it.copy (isLoading = true, error = null)}
            try{
                currentUserRepository.observeUser().collect { user ->
                    if (user == null) return@collect

                    _uiState.update {
                        it.copy(
                            userStats = UserStatistic(
                                gameStarts = user.gameStarts,
                                gameEnds = user.gameEnds,
                                totalTime = user.totalTime,
                                totalSteps = user.totalSteps,
                                dailyGameStarts = user.dailyGameStarts,
                                dailyGameEnds = user.dailyGameEnds,
                                dailyTime = user.dailyTime,
                                dailySteps = user.dailySteps,
                                bestRating = user.bestRating
                            ),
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
                        error = R.string.failed_to_load_statistic
                    )
                }
            }
        }
    }

    fun retry(){
        loadStats()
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