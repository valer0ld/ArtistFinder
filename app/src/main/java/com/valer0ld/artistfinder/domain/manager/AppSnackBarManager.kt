package com.valer0ld.artistfinder.domain.manager

import androidx.annotation.StringRes
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import javax.inject.Inject
import javax.inject.Singleton


data class AppSnackBarEvent(
    @StringRes val message: Int,
    val onAction: () -> Unit
)

@Singleton
class AppSnackBarManager @Inject constructor() {

    private val _events = Channel<AppSnackBarEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    suspend fun show(@StringRes message: Int, onAction: () -> Unit){
        _events.send(AppSnackBarEvent(
            message = message,
            onAction = onAction
        ))
    }
}