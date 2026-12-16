package com.valer0ld.artistfinder.presentation.screens.rating.components.states

import androidx.compose.runtime.Composable
import com.valer0ld.artistfinder.presentation.components.error.ErrorScreen

@Composable
fun RatingTableError(
    error: Int,
    onRetry: () -> Unit
) {
    ErrorScreen(error, onRetry, isChildrenScreen = false)
}