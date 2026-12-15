package com.valer0ld.artistfinder.presentation.screens.stats.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.domain.model.UserStatistic
import com.valer0ld.artistfinder.presentation.theme.extendedColors
import com.valer0ld.artistfinder.presentation.util.formatTotalTime
import com.valer0ld.artistfinder.presentation.viewmodel.StatisticUIState


@Composable
fun StatPanelTable(isLoading: Boolean, userStat: UserStatistic, modifier: Modifier = Modifier){
    Row(
        modifier = modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ){
        StatTextColumn(
            isLoading,
            textList = listOf(
                "",
                stringResource(R.string.games_started),
                stringResource(R.string.games_won),
                stringResource(R.string.total_time),
                stringResource(R.string.total_steps)
            ),
            textColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.weight(1f)
        )
        StatTextColumn(
            isLoading,
            textList = listOf(
                stringResource(R.string.general),
                userStat.gameStarts?.toString(),
                userStat.gameEnds?.toString(),
                if (userStat.totalTime == null) null else formatTotalTime(userStat.totalTime),
                userStat.totalSteps?.toString()
            ),
            modifier = Modifier.weight(1f)
        )
        StatTextColumn(
            isLoading,
            textList = listOf(
                stringResource(R.string.daily_game),
                userStat.dailyGameStarts?.toString(),
                userStat.dailyGameEnds?.toString(),
                if (userStat.dailyTime == null) null else formatTotalTime(userStat.dailyTime),
                userStat.dailySteps?.toString()
            ),
            containerColor = MaterialTheme.extendedColors.gold,
            modifier = Modifier.weight(1f)
        )
    }
}
