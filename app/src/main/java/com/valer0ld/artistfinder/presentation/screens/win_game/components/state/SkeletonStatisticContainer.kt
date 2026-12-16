package com.valer0ld.artistfinder.presentation.screens.win_game.components.state

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.components.loading.SkeletonTitleAndContentText
import com.valer0ld.artistfinder.presentation.model.TextPreset


@Composable
fun SkeletonStatisticContainer(){
    Spacer(Modifier.height(80.dp))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        SkeletonTitleAndContentText(
            TextPreset.body(stringResource(R.string.show_time), MaterialTheme.colorScheme.primaryContainer),
            50,
            modifier = Modifier.width(120.dp),
            false
        )
        SkeletonTitleAndContentText(
            TextPreset.body(stringResource(R.string.steps), MaterialTheme.colorScheme.primaryContainer),
            50,
            modifier = Modifier.width(120.dp),
            false
        )
    }
    Spacer(Modifier.height(60.dp))
}
