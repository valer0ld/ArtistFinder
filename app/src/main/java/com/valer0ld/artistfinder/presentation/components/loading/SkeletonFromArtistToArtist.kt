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
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.R


@Composable
fun SkeletonFromArtistToArtist(modifier: Modifier = Modifier){
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        SkeletonText(modifier, height = 40.dp)
        Icon(
            painter = painterResource(R.drawable.line_end_arrow_notch_24px),
            contentDescription = "Стрелка",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(40.dp)
        )
        SkeletonText(modifier, height = 40.dp)
    }
}