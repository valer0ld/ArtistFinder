package com.valer0ld.artistfinder.presentation.screens.rating.components.states

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.presentation.components.LazyColumnWithScrollbar
import com.valer0ld.artistfinder.presentation.theme.AppTheme

@Composable
fun RatingTableLoading(modifier: Modifier = Modifier){
    val listState = rememberLazyListState()

    LazyColumnWithScrollbar(
        listState = listState,
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .fillMaxWidth()
            .height(550.dp)
    ){
        LazyColumn(
            state = listState
        ) {
            items(20){
                SkeletonRecord()
            }
            item{
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
    SkeletonRecord(
        modifier
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .border(width = 2.dp,
                color = MaterialTheme.colorScheme.tertiaryContainer,
                shape = RoundedCornerShape(
                    bottomStart = 20.dp,
                    bottomEnd = 20.dp
                )
            )
    )
}


@Preview(showBackground = true)
@Composable
private fun RatingTableLoadingPreview(){
    AppTheme{
        RatingTableLoading()
    }
}