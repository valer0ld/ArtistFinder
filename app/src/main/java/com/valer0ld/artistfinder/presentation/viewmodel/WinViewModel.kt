package com.valer0ld.artistfinder.presentation.viewmodel

import android.os.SystemClock
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.manager.AppSnackBarManager
import com.valer0ld.artistfinder.domain.model.Artist
import com.valer0ld.artistfinder.domain.repository.CurrentGameRepository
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

data class WinUIState(
    val steps: List<Artist> = emptyList(),
    val totalStep: Int = 0,
    val duration: Long = 0,
    val isLoading: Boolean = false,
    val error: Int? = null
)


@HiltViewModel
class WinViewModel @Inject constructor(
    private val currentGameRepository: CurrentGameRepository,
    private val snackBarManager: AppSnackBarManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(WinUIState())
    val uiState: StateFlow<WinUIState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init{
        loadWinStats()
    }

    fun loadWinStats(){
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            _uiState.update { it.copy (isLoading = true, error = null)}
            try {
                currentGameRepository.game.collect { game ->
                    if (game == null) return@collect

                    _uiState.update {
                        it.copy(
                            steps = game.steps,
                            totalStep = game.currentStep,
                            duration = game.duration,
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
        loadWinStats()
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

    fun getStartArtist() = _uiState.value.steps.first()

    fun getTargetArtist() = _uiState.value.steps.last()

}