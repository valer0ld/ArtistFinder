package com.valer0ld.artistfinder.presentation.screens.rating

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.screens.rating.components.RatingTable
import com.valer0ld.artistfinder.presentation.viewmodel.RatingViewModel


@Composable
fun RatingScreen(innerPadding: PaddingValues, viewModel: RatingViewModel = hiltViewModel()){
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.error) {
        val error = state.error

        if (error != null && (state.currentPlayer.id != -1L)) {
            viewModel.showSnackBar(error, viewModel::retry)
            viewModel.onErrorShown()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(innerPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = stringResource(R.string.daily_games_rating),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
            textAlign = TextAlign.Center
        )
        RatingTable(state, viewModel::retry)
    }
}