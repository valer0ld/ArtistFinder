package com.valer0ld.artistfinder.presentation.screens.profile_main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.screens.home.components.DailyGameBox
import com.valer0ld.artistfinder.presentation.screens.home.components.states.ErrorDailyGameBox
import com.valer0ld.artistfinder.presentation.screens.home.components.states.LoadingDailyGameBox
import com.valer0ld.artistfinder.presentation.screens.profile_main.components.OptionButton
import com.valer0ld.artistfinder.presentation.screens.profile_main.components.UserProfileViewer
import com.valer0ld.artistfinder.presentation.screens.profile_main.components.states.UserProfileError
import com.valer0ld.artistfinder.presentation.screens.profile_main.components.states.UserProfileLoading
import com.valer0ld.artistfinder.presentation.theme.AppTheme
import com.valer0ld.artistfinder.presentation.viewmodel.ProfileViewModel

@Composable
fun ProfileMain(
    innerPadding: PaddingValues,
    onGamesClick: ()->Unit,
    onSettingsClick: ()->Unit,
    onStatsClick: ()->Unit,
    viewModel: ProfileViewModel = hiltViewModel()){
    Column(
        modifier = Modifier
            .padding(bottom = innerPadding.calculateBottomPadding())
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ){
        val state by viewModel.uiState.collectAsStateWithLifecycle()

        LaunchedEffect(state.error) {
            val error = state.error

            if (error != null && (state.avatarLocal != null || state.avatarUrl != null)) {
                viewModel.showSnackBar(error, viewModel::retry)
                viewModel.onErrorShown()
            }
        }


        when {
            state.isLoading && (state.avatarLocal == null && state.avatarUrl == null) -> {
                UserProfileLoading()
            }
            state.error != null && (state.avatarLocal == null && state.avatarUrl == null) -> {
                UserProfileError(state.error!!, viewModel::retry)
            }
            else -> {
                UserProfileViewer(state)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
        OptionButton(stringResource(R.string.my_games), R.drawable.list_24px) {
            onGamesClick()
        }
        Spacer(modifier = Modifier.height(20.dp))
        OptionButton(stringResource(R.string.settings), R.drawable.settings_24px){
            onSettingsClick()
        }
        Spacer(modifier = Modifier.height(20.dp))
        OptionButton(stringResource(R.string.statistic), R.drawable.outline_show_chart_24){
            onStatsClick()
        }
    }
}


@Preview
@Composable
fun ProfileMainPreview(){
    AppTheme{
        ProfileMain(PaddingValues(),{},{}, {})
    }
}