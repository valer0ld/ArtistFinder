package com.valer0ld.artistfinder.presentation.screens.rating.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.presentation.components.LazyColumnWithScrollbar
import com.valer0ld.artistfinder.presentation.screens.rating.components.states.RatingTableError
import com.valer0ld.artistfinder.presentation.screens.rating.components.states.RatingTableLoading
import com.valer0ld.artistfinder.presentation.viewmodel.RatingUIState


@Composable
fun RatingTable(state: RatingUIState, onRetry: ()->Unit){
    var selectedIndex by remember { mutableLongStateOf(-1L) }
    val listState = rememberLazyListState()

    val players = state.players
    val currentPlayer = state.currentPlayer

    Surface(
        modifier = Modifier.padding(horizontal = 15.dp).fillMaxWidth(),
        shape = RoundedCornerShape(
            20.dp
        ),
        shadowElevation = 6.dp
    ){
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ){
            TableHeader()
            Box(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .fillMaxWidth()
                    .height(550.dp)
            ){
                when {
                    (state.isLoading && (state.currentPlayer.id == -1L)) -> {
                        RatingTableLoading(Modifier.align(Alignment.BottomCenter))
                    }
                    (state.error != null && (state.currentPlayer.id == -1L)) -> {
                        RatingTableError(state.error, onRetry)
                    }
                    else -> {
                        LazyColumnWithScrollbar(
                            listState = listState,
                            isExpanded = selectedIndex != -1L,
                            modifier = Modifier
                                .fillMaxSize()
                        ){
                            LazyColumn(
                                state = listState
                            ) {
                                itemsIndexed(
                                    items = players,
                                    key = { _, item -> item.id}
                                ){ index, player ->
                                    val isExpanded = selectedIndex == player.id

                                    PlayerRecordAndStats(
                                        player = player,
                                        currentPlayerId = currentPlayer.id,
                                        index = index + 1,
                                        isExpanded = isExpanded
                                    ){
                                        selectedIndex =  if (isExpanded) -1 else player.id
                                    }
                                }
                                item{
                                    Spacer(modifier = Modifier.height(40.dp))
                                }
                            }
                        }
                        CurrentPlayerRecordAndStats(
                            modifier = Modifier.align(Alignment.BottomCenter),
                            currentPlayer = currentPlayer
                        )
                    }
                }
            }
        }
    }

}