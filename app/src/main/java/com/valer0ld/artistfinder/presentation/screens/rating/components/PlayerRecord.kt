package com.valer0ld.artistfinder.presentation.screens.rating.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.model.RatingPlayer
import com.valer0ld.artistfinder.presentation.theme.extendedColors


@Composable
fun PlayerRecord(player: RatingPlayer, index: Int, onPlayerClick: ()->Unit){
    val avatar = player.pictureUrl
        ?.takeIf { it.isNotBlank() }

    val avatarModel: Any = avatar ?: R.drawable.webp_user_icon_black

    TableItem(
        modifier = Modifier
            .clickable { onPlayerClick() }
            .background( when (index){
                1 -> MaterialTheme.extendedColors.gold.copy(0.5f)
                2 -> MaterialTheme.extendedColors.silver.copy(0.5f)
                3 -> MaterialTheme.extendedColors.bronze.copy(0.5f)
                else -> Color.Transparent
            })
    ){
        RatingText(index.toString(), modifier = Modifier.weight(1f))
        VerticalDivider(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.2f))
        AsyncImage(
            model = avatarModel,
            contentDescription = "default profile picture",
            modifier = Modifier.size(35.dp).weight(1.5f),
            contentScale = ContentScale.Crop,
        )
        RatingText(player.username, modifier = Modifier.weight(3.5f))
        VerticalDivider(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.2f))
        RatingText(player.sumScore.toString(), modifier = Modifier.weight(2f))
    }
}
