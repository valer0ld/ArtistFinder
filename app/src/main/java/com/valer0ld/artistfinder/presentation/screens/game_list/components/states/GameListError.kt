package com.valer0ld.artistfinder.presentation.screens.game_list.components.states

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.components.error.ErrorScreen
import com.valer0ld.artistfinder.presentation.theme.AppTheme

@Composable
fun GameListError(
    error: Int,
    onRetry: () -> Unit
) {
    ErrorScreen(error, onRetry)
}


@Preview
@Composable
private fun GameListErrorPreview(){
    AppTheme{
        GameListError(R.string.failed_to_load_profile, {})
    }
}
