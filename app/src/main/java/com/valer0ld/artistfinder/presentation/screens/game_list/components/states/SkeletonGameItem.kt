package com.valer0ld.artistfinder.presentation.screens.game_list.components.states

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.presentation.components.loading.shimmer


@Composable
fun SkeletonGameItem(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(85.dp)
            .shimmer(false)
    )
}
