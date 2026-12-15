package com.valer0ld.artistfinder.presentation.screens.stats.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.domain.model.UserStatistic
import com.valer0ld.artistfinder.presentation.components.loading.SkeletonText
import com.valer0ld.artistfinder.presentation.theme.AppTheme

@Composable
fun StatTextColumn(
    isLoading: Boolean,
    textList: List<String?>,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = MaterialTheme.typography.headlineSmall,
    textColor: Color = MaterialTheme.colorScheme.tertiary,
    containerColor: Color = Color.Transparent,
){
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(30.dp))
            .background(
                if (containerColor == Color.Transparent) Color.Transparent
                else containerColor.copy(alpha = 0.5f)
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        textList.forEach { text ->
            Box(modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ){
                if (text == null && isLoading){
                    SkeletonText(
                        modifier = Modifier.width(80.dp),
                        onDark = false
                    )
                }else {
                    Text(
                        textAlign = TextAlign.Center,
                        style = textStyle,
                        color = textColor,
                        text = text ?: ""
                    )
                }

            }
        }
    }
}

@Preview
@Composable
fun GameListPreview(){
    AppTheme{
        StatPanel(false, UserStatistic(
            gameStarts = 0,
            gameEnds = 0,
            totalTime = 0,
            totalSteps = 0,
            dailyGameStarts = 0,
            dailyGameEnds = 0,
            dailyTime = 0,
            dailySteps = 0,
            bestRating = 0
        ))
    }
}
