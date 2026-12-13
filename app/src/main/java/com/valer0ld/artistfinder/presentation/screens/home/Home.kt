package com.valer0ld.artistfinder.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.model.Artist
import com.valer0ld.artistfinder.presentation.components.loading.SkeletonFromArtistToArtist
import com.valer0ld.artistfinder.presentation.screens.home.components.DailyGameBox
import com.valer0ld.artistfinder.presentation.screens.home.components.GameBuilderBox
import com.valer0ld.artistfinder.presentation.screens.home.components.states.ErrorDailyGameBox
import com.valer0ld.artistfinder.presentation.screens.home.components.states.LoadingDailyGameBox
import com.valer0ld.artistfinder.presentation.theme.AppTheme
import com.valer0ld.artistfinder.presentation.viewmodel.HomeViewModel

@Composable
fun Home(innerPadding: PaddingValues, onGameClick: ()->Unit, viewModel: HomeViewModel = hiltViewModel()){
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current


    LaunchedEffect(state.error) {
        val error = state.error

        if (error != null && state.dailyStartArtist.name.isNotEmpty()) {
            viewModel.showSnackBar(error, viewModel::retry)
            viewModel.onErrorShown()
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .pointerInput(Unit){
                detectTapGestures {
                    focusManager.clearFocus()
                }
            }
            .padding(bottom = innerPadding.calculateBottomPadding())
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ){
        GameBuilderBox(
            state,
            onStartValueChanged = viewModel::onStartValueChanged,
            onEndValueChanged = viewModel::onEndValueChanged,
            onGameClick = {
                viewModel.onGameStart(false, onGameClick)
            },
            onShuffleClick = viewModel::randomArtists
        )
        Text(
            stringResource(R.string.or_try),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(40.dp)
        )

        when {
            state.isLoading && state.dailyStartArtist.name.isEmpty() -> {
                LoadingDailyGameBox()
            }
            state.error != null && state.dailyStartArtist.name.isEmpty() -> {
                ErrorDailyGameBox(state.error!!, viewModel::retry)
            }
            else -> {
                DailyGameBox(
                    state.dailyStartArtist.name,
                    state.dailyEndArtist.name,
                    onGameClick = {
                        viewModel.onGameStart(true, onGameClick)
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun HomePreview() {
    AppTheme{
        Home(PaddingValues(), {})
    }
}
