package com.valer0ld.artistfinder.presentation.screens.game.components.state

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.components.loading.SkeletonTitleAndContentText
import com.valer0ld.artistfinder.presentation.model.TextPreset
import com.valer0ld.artistfinder.presentation.theme.AppTheme

@Composable
fun GameScreenLoading(innerPadding: PaddingValues){

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .padding(bottom = innerPadding.calculateBottomPadding())
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        SkeletonTitleAndContentText(
            TextPreset.body(stringResource(R.string.target),
                colorScheme.outlineVariant),
            60,
            Modifier.width(150.dp),
            false
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly){
            SkeletonTitleAndContentText(
                TextPreset.bodyM(stringResource(R.string.time), colorScheme.outlineVariant),
                50,
                Modifier.width(110.dp),
                false
            )
            SkeletonTitleAndContentText(
                TextPreset.bodyM(stringResource(R.string.current_step), colorScheme.outlineVariant),
                50,
                Modifier.width(110.dp),
                false
            )
        }
        SkeletonMainGamePanel()
    }
}

@Preview
@Composable
fun GameScreenLoadingPreview(){
    AppTheme{
        GameScreenLoading(PaddingValues())
    }
}