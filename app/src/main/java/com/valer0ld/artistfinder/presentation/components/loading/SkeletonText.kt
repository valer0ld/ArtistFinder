package com.valer0ld.artistfinder.presentation.components.loading

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun SkeletonText(
    modifier: Modifier = Modifier,
    height: Dp = 30.dp,
    onDark: Boolean = true
) {
    Box(
        modifier = modifier
            .height(height)
            .shimmer(onDark)
    )
}