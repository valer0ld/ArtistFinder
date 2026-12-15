package com.valer0ld.artistfinder.presentation.screens.rating.components.states

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.presentation.components.loading.shimmer
import com.valer0ld.artistfinder.presentation.screens.rating.components.TableItem
import com.valer0ld.artistfinder.presentation.theme.AppTheme


@Composable
fun SkeletonRecord(modifier: Modifier = Modifier){
    TableItem(
        modifier = modifier
            .background(Color.Transparent)
    ){
        SkeletonRatingText(modifier = Modifier.weight(1f), 30)
        VerticalDivider(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.2f))
        Box(
            modifier = Modifier.weight(1.5f),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .size(35.dp)
                    .shimmer(false)
            )
        }
        SkeletonRatingText(modifier = Modifier.weight(3.5f), 100)
        VerticalDivider(color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.2f))
        SkeletonRatingText(modifier = Modifier.weight(2f), 50)
    }
    HorizontalDivider(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f))
}


@Preview(showBackground = true)
@Composable
private fun SkeletonRecordPreview(){
    AppTheme{
        SkeletonRecord()
    }
}
