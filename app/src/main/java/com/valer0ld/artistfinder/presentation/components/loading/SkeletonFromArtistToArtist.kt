package com.valer0ld.artistfinder.presentation.components.loading

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.model.TextPreset


@Composable
fun SkeletonFromArtistToArtist(modifier: Modifier = Modifier, height: Int = 30, onDark: Boolean = true){
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        SkeletonTitleAndContentText(
            title = TextPreset.bodyS(stringResource(R.string.start), MaterialTheme.colorScheme.primary),
            modifier = modifier,
            height = height,
            onDark = onDark
        )
        Icon(
            painter = painterResource(R.drawable.line_end_arrow_notch_24px),
            contentDescription = "Стрелка",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(40.dp)
        )
        SkeletonTitleAndContentText(
            title = TextPreset.bodyS(stringResource(R.string.target), MaterialTheme.colorScheme.primary),
            modifier = modifier,
            height = height,
            onDark = onDark
        )
    }
}