package com.valer0ld.artistfinder.presentation.screens.game_list.components.states

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.presentation.theme.AppTheme
import androidx.compose.ui.Alignment
import com.valer0ld.artistfinder.presentation.components.LazyColumnWithScrollbar

@Composable
fun GameListLoading(){
    val listState = rememberLazyListState()


    LazyColumnWithScrollbar(
        listState = listState,
        modifier = Modifier
            .fillMaxSize()
    ) {
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(start = 10.dp, end = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            items(10){
                SkeletonGameItem()
                Spacer(Modifier.height(10.dp))
            }

            item{
                Spacer(Modifier.height(100.dp))
            }
        }
    }
}

@Preview
@Composable
private fun GameListLoadingPreview(){
    AppTheme{
        GameListLoading()
    }
}
