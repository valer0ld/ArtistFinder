package com.valer0ld.artistfinder.presentation.screens.game.components.state

import androidx.compose.runtime.Composable
import com.valer0ld.artistfinder.presentation.components.error.ErrorScreen

@Composable
fun WinGameError(
    error: Int,
    onRetry: () -> Unit
) {
    ErrorScreen(error, onRetry, isChildrenScreen = false)
}