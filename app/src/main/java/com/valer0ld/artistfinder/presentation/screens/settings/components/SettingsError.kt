package com.valer0ld.artistfinder.presentation.screens.settings.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.components.error.ErrorScreen
import com.valer0ld.artistfinder.presentation.theme.AppTheme

@Composable
fun SettingsError(
    error: Int,
    onRetry: () -> Unit
) {
    ErrorScreen(error, onRetry)
}


@Preview
@Composable
private fun GameListErrorPreview(){
    AppTheme{
        SettingsError(R.string.failed_to_load_settings, {})
    }
}
