package com.valer0ld.artistfinder.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.manager.AppSnackBarManager
import com.valer0ld.artistfinder.domain.manager.GameSessionManager
import com.valer0ld.artistfinder.domain.model.Artist
import com.valer0ld.artistfinder.domain.model.TempArtist
import com.valer0ld.artistfinder.domain.repository.CurrentGameRepository
import com.valer0ld.artistfinder.domain.repository.CurrentUserRepository
import com.valer0ld.artistfinder.domain.repository.DailyGameRepository
import com.valer0ld.artistfinder.domain.validation.error_enums.ArtistSearchError
import com.valer0ld.artistfinder.domain.validation.validators.validateArtist
import kotlinx.coroutines.Job
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

data class HomeUIState(
    val dailyStartArtist: Artist = Artist("", 0),
    val dailyEndArtist: Artist = Artist("", 0),
    val searchStartArtist: String = "",
    val searchEndArtist: String = "",
    val searchStartList: List<Artist> = emptyList(),
    val searchEndList: List<Artist> = emptyList(),
    val isLoading: Boolean = false,
    val error: Int? = null,
    val startArtistError: ArtistSearchError? = null,
    val endArtistError: ArtistSearchError? = null
)

enum class SearchArtist{
    START,
    END
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val currentGameRepository: CurrentGameRepository,
    private val currentUserRepository: CurrentUserRepository,
    private val gameSessionManager: GameSessionManager,
    private val dailyGameRepository: DailyGameRepository,
    private val snackBarManager: AppSnackBarManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUIState())
    val uiState: StateFlow<HomeUIState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        loadDailyArtist()

        _uiState.update {
            it.copy(
                error = R.string.failed_to_load_daily_game
            )
        }
    }

    fun retry(){
        loadDailyArtist()
    }

    fun loadDailyArtist(){
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {
            _uiState.update { it.copy (isLoading = true, error = null)}
            try{
                val (start, target) = dailyGameRepository.getArtists()

                _uiState.update {
                    it.copy(
                        dailyStartArtist = start,
                        dailyEndArtist = target,
                        isLoading = false
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception){
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = R.string.failed_to_load_daily_game
                    )
                }
            }
        }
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


    fun onGameStart(isDaily: Boolean, onSuccess: ()->Unit){
        viewModelScope.launch {
            if (isDaily) currentGameRepository.startGame(_uiState.value.dailyStartArtist, _uiState.value.dailyEndArtist, true)
            else {
                if (validateData()){
                    val startArtist = Artist(_uiState.value.searchStartArtist, 0)
                    val endArtist = Artist(_uiState.value.searchEndArtist, 0)
                    currentGameRepository.startGame(startArtist, endArtist, false)
                }
                else return@launch
            }
            currentUserRepository.startGame(isDaily)
            gameSessionManager.reset()
            onSuccess()
        }
    }

    fun validateData(): Boolean{
        val state = _uiState.value

        val first = validateArtist(state.searchStartArtist)
        val second = validateArtist(state.searchEndArtist)

        _uiState.update {
            it.copy(
                startArtistError = first,
                endArtistError = second
            )
        }

        return !(first != null || second != null)
    }

    fun onStartValueChanged(value: String){

        _uiState.update { state ->
            state.copy(
                searchStartArtist = value,
                startArtistError = if (state.startArtistError != null){
                    validateArtist(value)
                } else {
                    null
                }
            )
        }

        loadSearchList(SearchArtist.START, value)
    }

    fun onEndValueChanged(value: String){

        _uiState.update { state ->
            state.copy(
                searchEndArtist = value,
                endArtistError = if (state.endArtistError != null){
                    validateArtist(value)
                } else {
                    null
                }
            )
        }

        loadSearchList(SearchArtist.END, value)
    }

    fun loadSearchList(searchArtist: SearchArtist, value: String){
        when(searchArtist){
            SearchArtist.START -> {
                if (value != "") _uiState.update { it.copy (searchStartList = TempArtist.list) }
                else  _uiState.update { it.copy (searchStartList = emptyList()) }
            }
            SearchArtist.END -> {
                if (value != "") _uiState.update { it.copy (searchEndList = TempArtist.list) }
                else  _uiState.update { it.copy (searchEndList = emptyList()) }
            }
        }
    }

    fun randomArtists(){
        _uiState.update { it.copy (
            searchStartArtist = TempArtist.list[0].name,
            searchEndArtist = TempArtist.list[1].name
        ) }
    }
}