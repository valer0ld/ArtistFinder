package com.valer0ld.artistfinder.presentation.components.error

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.components.BouncingIconButton

@Composable
fun ErrorSnackBar(snackBarData: SnackbarData){

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                bottom = 20.dp,
                start = 20.dp,
                end = 20.dp
            )
            .heightIn(min = 60.dp),
        shape = RoundedCornerShape(30.dp),
        color = MaterialTheme.colorScheme.surface.copy(0.95f),
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = snackBarData.visuals.message,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(4f)
            )

            BouncingIconButton(
                icon = R.drawable.replay_24px,
                color = MaterialTheme.colorScheme.tertiaryContainer,
                label = stringResource(R.string.retry),
                size = 45.dp,
                onIconClick = snackBarData::performAction,
                modifier = Modifier.weight(1f)
            )

            BouncingIconButton(
                icon = R.drawable.close_24px,
                color = MaterialTheme.colorScheme.error,
                label = stringResource(R.string.dismiss),
                size = 45.dp,
                onIconClick = snackBarData::dismiss,
                modifier = Modifier.weight(1f)
            )
        }
    }
}