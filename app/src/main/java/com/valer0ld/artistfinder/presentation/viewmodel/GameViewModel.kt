package com.valer0ld.artistfinder.presentation.viewmodel

import android.os.SystemClock
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.manager.AppSnackBarManager
import com.valer0ld.artistfinder.domain.manager.GameSessionManager
import com.valer0ld.artistfinder.domain.model.Artist
import com.valer0ld.artistfinder.domain.repository.CurrentGameRepository
import com.valer0ld.artistfinder.domain.repository.CurrentUserRepository
import com.valer0ld.artistfinder.domain.repository.GameListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.milliseconds


data class GameUIState(
    val targetArtist: Artist = Artist("", 0),
    val currentArtist: Artist = Artist("", 0),
    val similarArtists: List<Artist> = emptyList(),
    val currentStep: Int = 0,
    val currentReturns: Int = 0,
    val processingButtonId: Int? = null,
    val startTime: Long = 0,
    val isLoading: Boolean = false,
    val error: Int? = null
)

@HiltViewModel
class GameViewModel @Inject constructor(
    private val currentGameRepository: CurrentGameRepository,
    private val currentUserRepository: CurrentUserRepository,
    private val gameListRepository: GameListRepository,
    private val gameSessionManager: GameSessionManager,
    private val snackBarManager: AppSnackBarManager
): ViewModel() {

    private val _uiState = MutableStateFlow(GameUIState())
    val uiState: StateFlow<GameUIState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init{
        loadGame()
    }

    fun loadGame(){
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            _uiState.update { it.copy (isLoading = true, error = null)}
            try {
                currentGameRepository.game.collect { game ->
                    if (game == null) return@collect

                    _uiState.update {
                        it.copy(
                            targetArtist = game.targetArtist,
                            currentArtist = game.currentArtist,
                            similarArtists = game.currentArtist.similarArtist ?: emptyList(),
                            currentStep = game.currentStep,
                            currentReturns = game.currentReturns,
                            startTime = game.startTime,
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
                        error = R.string.failed_to_load_game
                    )
                }
            }
        }
    }

    fun retry(){
        loadGame()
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

    fun onArtistButtonClick(buttonId: Int, artist: Artist, onWinGame: ()->Unit) {
        if (_uiState.value.processingButtonId != null) return


        _uiState.update { it.copy (processingButtonId = buttonId) }

        viewModelScope.launch {
            try {
                gameSessionManager.mutex.lock()
                try {
                    if (!gameSessionManager.isFinalized){
                        currentGameRepository.selectArtist(artist)
                        if (currentGameRepository.isWin()){

                            val game = currentGameRepository.onWin(SystemClock.elapsedRealtime() - _uiState.value.startTime)
                            currentUserRepository.addGameStats(game.isDaily, game.duration, game.currentStep, true)
                            gameListRepository.upsert(game)

                            gameSessionManager.markFinalized()

                            onWinGame()
                        }
                    }
                } finally {
                    gameSessionManager.mutex.unlock()
                }

                delay(100.milliseconds)

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                showSnackBar(
                    error = R.string.failed_to_load_game,
                    onAction = {
                        onArtistButtonClick(buttonId, artist, onWinGame)
                    }
                )
            } finally {
                _uiState.update { it.copy (processingButtonId = null) }
            }
        }
    }

    fun onUpdateState(){
        viewModelScope.launch{
            currentGameRepository.clear()
        }
    }
}