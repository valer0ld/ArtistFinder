package com.valer0ld.artistfinder.presentation.screens.rating.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.model.RatingPlayer
import com.valer0ld.artistfinder.presentation.components.ExpandedAnimatedComponent
import com.valer0ld.artistfinder.presentation.util.formatTotalTime


@Composable
fun ExpandedPlayerStats(expand: Boolean, player: RatingPlayer){
    ExpandedAnimatedComponent(expand) {
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.tertiaryContainer),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            TableItem{
                RatingText(stringResource(R.string.games_won), modifier = Modifier.weight(1f), color =  MaterialTheme.colorScheme.onPrimaryContainer)
                RatingText(stringResource(R.string.total_steps), modifier = Modifier.weight(1f), color =  MaterialTheme.colorScheme.onPrimaryContainer)
                RatingText(stringResource(R.string.total_time), modifier = Modifier.weight(1f), color =  MaterialTheme.colorScheme.onPrimaryContainer)
            }
            TableItem{
                RatingText(player.dailyGames.toString(), modifier = Modifier.weight(1f), color =  MaterialTheme.colorScheme.onPrimaryContainer)
                RatingText(player.dailySteps.toString(), modifier = Modifier.weight(1f), color =  MaterialTheme.colorScheme.onPrimaryContainer)
                RatingText(formatTotalTime(player.dailyTime), modifier = Modifier.weight(1f), color =  MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }
    }
}