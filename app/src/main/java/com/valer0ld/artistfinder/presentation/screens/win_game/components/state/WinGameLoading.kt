package com.valer0ld.artistfinder.presentation.screens.win_game.components.state

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.components.loading.SkeletonFromArtistToArtist
import com.valer0ld.artistfinder.presentation.screens.win_game.components.StepsHeader
import com.valer0ld.artistfinder.presentation.theme.AppTheme

@Composable
fun WinGameLoading(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(PaddingValues(start = 10.dp, end = 10.dp,top = 100.dp)),
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
            Column(horizontalAlignment = Alignment.CenterHorizontally){
                Icon(
                    painter = painterResource(R.drawable.trophy_24px),
                    contentDescription = "win trophy",
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(70.dp)
                )
                Text(
                    text = stringResource(R.string.victory),
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Spacer(Modifier.height(50.dp))

            SkeletonFromArtistToArtist(modifier = Modifier.width(120.dp), height = 25, onDark = false)

            SkeletonStatisticContainer()

            StepsHeader(
                expanded = false,
                onToggle = {}
            )
    }
}

@Preview
@Composable
private fun WinGameLoadingPreview(){
    AppTheme{
        WinGameLoading()
    }
}