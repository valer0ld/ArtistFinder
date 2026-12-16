package com.valer0ld.artistfinder.presentation.screens.game.components.state

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.valer0ld.artistfinder.presentation.components.error.ErrorScreen

@Composable
fun GameScreenError(
    error: Int,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    ErrorScreen(error, onRetry, modifier, false)
}