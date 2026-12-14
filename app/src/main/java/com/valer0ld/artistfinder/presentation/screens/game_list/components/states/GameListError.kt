package com.valer0ld.artistfinder.presentation.screens.game_list.components.states

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import com.valer0ld.artistfinder.presentation.components.TitleAndContentText
import com.valer0ld.artistfinder.presentation.model.TextPreset
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.valer0ld.artistfinder.presentation.theme.AppTheme

@Composable
fun GameListError(
    error: Int,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(250.dp))

        TitleAndContentText(
            title = TextPreset.titleS(stringResource(R.string.error), MaterialTheme.colorScheme.error),
            content = TextPreset.titleL(stringResource(error), MaterialTheme.colorScheme.onBackground),
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(Modifier.height(10.dp))

        Button(
            onClick = onRetry,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 50.dp),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 1.dp,
            )
        ) {
            Icon(
                painter = painterResource((R.drawable.replay_24px)),
                contentDescription = stringResource(R.string.retry),
                modifier = Modifier.size(30.dp)
            )
            Spacer(Modifier.width(10.dp))
            Text(stringResource(R.string.retry), color = MaterialTheme.colorScheme.onPrimary, style = MaterialTheme.typography.titleLarge)
        }
    }
}


@Preview
@Composable
private fun GameListErrorPreview(){
    AppTheme{
        GameListError(R.string.failed_to_load_profile, {})
    }
}
