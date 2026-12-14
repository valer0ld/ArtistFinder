package com.valer0ld.artistfinder.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.manager.AppSnackBarManager
import com.valer0ld.artistfinder.domain.manager.GameSessionManager
import com.valer0ld.artistfinder.domain.model.Game
import com.valer0ld.artistfinder.domain.repository.CurrentGameRepository
import com.valer0ld.artistfinder.domain.repository.CurrentUserRepository
import com.valer0ld.artistfinder.domain.repository.GameListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

data class GameListUIState(
    val gameList: List<Game> = emptyList(),
    val isLoading: Boolean = false,
    val error: Int? = null
)

@HiltViewModel
class GameListViewModel @Inject constructor(
    private val currentGameRepository: CurrentGameRepository,
    private val currentUserRepository: CurrentUserRepository,
    private val gameListRepository: GameListRepository,
    private val gameSessionManager: GameSessionManager,
    private val snackBarManager: AppSnackBarManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(GameListUIState())
    val uiState: StateFlow<GameListUIState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        loadList()
    }

    fun onGameStart(id: Long, onSuccess: ()->Unit){
        viewModelScope.launch {
            try {
                val game = gameListRepository.getGame(id)

                if (game != null){
                    currentGameRepository.startGame(game.start, game.target, false)
                    currentUserRepository.startGame(false)
                    gameSessionManager.reset()
                    onSuccess()
                }
            } catch (e: Exception) {
            Log.e("MY_LOG", "Ошибка при запуске игры", e)
            }
        }
    }

    fun loadList(){
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            _uiState.update { it.copy (isLoading = true, error = null)}
            try{
                gameListRepository.observeGames().collect { games ->
                    if (games == null) return@collect

                    _uiState.update {
                        it.copy(
                            gameList = games.asReversed(),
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
                        error = R.string.failed_to_load_games_list
                    )
                }
            }
        }
    }

    fun retry(){
        loadList()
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