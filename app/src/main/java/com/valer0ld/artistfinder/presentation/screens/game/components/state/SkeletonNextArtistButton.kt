package com.valer0ld.artistfinder.presentation.screens.game.components.state

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.presentation.components.loading.SkeletonText
import com.valer0ld.artistfinder.presentation.components.loading.shimmer
import com.valer0ld.artistfinder.presentation.theme.AppTheme


@Composable
fun SkeletonNextArtistButton(top: Boolean, modifier: Modifier = Modifier){
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .padding(5.dp)
            .then(modifier),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        if (top){
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.TopCenter
            ){
                SkeletonText(
                    modifier = Modifier.width(100.dp),
                    onDark = false
                )
            }
        }

        Box(
            modifier = Modifier
                .weight(5f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.Transparent),
        ){
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .shimmer(onDark = false),

            )
        }

        if (!top){
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.BottomCenter
            ){

                SkeletonText(
                    modifier = Modifier.width(100.dp),
                    onDark = false
                )
            }
        }
    }

}

@Preview
@Composable
fun SkeletonNextArtistButtonPreview(){
    AppTheme{
        SkeletonNextArtistButton(true)
    }
}