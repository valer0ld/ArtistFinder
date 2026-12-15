package com.valer0ld.artistfinder.presentation.screens.rating.components.states

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.presentation.components.loading.SkeletonText


@Composable
fun SkeletonRatingText(modifier: Modifier = Modifier, width: Int){
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        SkeletonText(modifier = Modifier.width(width.dp), height = 25.dp, onDark = false)
    }
}