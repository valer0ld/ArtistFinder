package com.valer0ld.artistfinder.presentation.screens.rating.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.components.ExpandedAnimatedComponent
import com.valer0ld.artistfinder.domain.model.RatingPlayer
import com.valer0ld.artistfinder.presentation.theme.extendedColors
import com.valer0ld.artistfinder.presentation.util.formatTotalTime


@Composable
fun PlayerRecordAndStats(
    player: RatingPlayer,
    currentPlayerId: Long,
    index: Int,
    isExpanded: Boolean,
    onRecordClick: ()->Unit
){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (player.id == currentPlayerId) {
                    Modifier.border(
                        width = 2.dp,
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                    )
                }
                else Modifier
            )
    ){
        PlayerRecord(player, index, onRecordClick)
    }
    ExpandedPlayerStats(isExpanded, player)
    HorizontalDivider(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f))
}
