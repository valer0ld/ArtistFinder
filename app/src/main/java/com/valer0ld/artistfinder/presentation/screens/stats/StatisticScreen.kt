package com.valer0ld.artistfinder.presentation.screens.stats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.valer0ld.artistfinder.presentation.components.ChildrenScreen
import com.valer0ld.artistfinder.presentation.screens.stats.components.StatError
import com.valer0ld.artistfinder.presentation.screens.stats.components.StatPanel
import com.valer0ld.artistfinder.presentation.viewmodel.StatisticViewModel

@Composable
fun StatisticScreen(innerPadding: PaddingValues, onBackArrow: ()->Unit, viewModel: StatisticViewModel = hiltViewModel()){
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.error) {
        val error = state.error

        if (error != null && (state.userStats.dailyTime != null)) {
            viewModel.showSnackBar(error, viewModel::retry)
            viewModel.onErrorShown()
        }
    }

    ChildrenScreen(onBackArrow) {
        Column(
            modifier = Modifier
                .padding(bottom = innerPadding.calculateBottomPadding())
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ){
            if (state.error != null && state.userStats.dailyTime == null){
                StatError(state.error!!, viewModel::retry)
            }else{
                StatPanel(state.isLoading, state.userStats)
            }
        }
    }
}