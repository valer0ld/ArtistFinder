package com.valer0ld.artistfinder.presentation.components.loading

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.presentation.model.TextConfig


@Composable
fun SkeletonTitleAndContentText(title: TextConfig,  height: Int, modifier: Modifier = Modifier, onDark: Boolean = true){
    Box(
        contentAlignment = Alignment.Center
    ){
        Column(horizontalAlignment = Alignment.CenterHorizontally){
            Text(text = title.text,
                style = title.style,
                color = title.color,
                textAlign = TextAlign.Center)

            SkeletonText(
                modifier = modifier,
                height.dp,
                onDark
            )
        }
    }

}