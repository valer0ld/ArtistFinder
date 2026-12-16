package com.valer0ld.artistfinder.presentation.screens.game.components.state

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.presentation.components.loading.SkeletonText
import com.valer0ld.artistfinder.presentation.theme.AppTheme


@Composable
fun SkeletonMainGamePanel() {
    Box(contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .height(450.dp)
        ) {
            for (i in 0..1) {
                Row(Modifier.weight(1f).fillMaxWidth().padding(start = 6.dp, end = 6.dp)) {
                    for (y in 0..1) {
                        val buttonId = (y + i * 2)

                        SkeletonNextArtistButton(
                            top = buttonId < 2,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
        Box(
            Modifier
                .size(130.dp)
                .clip(shape = RoundedCornerShape(60.dp))
                .background(MaterialTheme.colorScheme.primaryContainer)
                .border(2.dp, MaterialTheme.colorScheme.onPrimaryContainer, RoundedCornerShape(60.dp))
                .clickable{},
            contentAlignment = Alignment.Center,
        ) {
            SkeletonText(
                modifier = Modifier.width(80.dp),
            )
        }
    }
}

@Preview
@Composable
fun SkeletonMainGamePanelPreview(){
    AppTheme{
        SkeletonMainGamePanel()
    }
}