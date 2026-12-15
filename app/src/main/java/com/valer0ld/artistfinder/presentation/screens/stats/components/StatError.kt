package com.valer0ld.artistfinder.presentation.screens.stats.components

import androidx.compose.runtime.Composable
import com.valer0ld.artistfinder.presentation.components.error.ErrorScreen


@Composable
fun StatError(
    error: Int,
    onRetry: () -> Unit
) {
    ErrorScreen(error, onRetry)
}