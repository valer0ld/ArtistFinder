package com.valer0ld.artistfinder.presentation.screens.auth.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.components.CustomTextField
import com.valer0ld.artistfinder.presentation.viewmodel.RegisterViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds


@Composable
fun RegisterPanel(viewModel: RegisterViewModel = hiltViewModel(), onRegister: ()->Unit){
    val state by viewModel.uiState.collectAsStateWithLifecycle()


    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) onRegister()
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 6.dp,
        color = MaterialTheme.colorScheme.surfaceVariant
    ){
        Column(
            modifier = Modifier.padding(15.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            Spacer(Modifier.height(20.dp))

            CustomTextField(stringResource(R.string.username),state.userName, null, viewModel::onUserNameChange, Modifier)

            Spacer(Modifier.height(10.dp))

            CustomTextField(stringResource(R.string.email), state.email, state.emailError, viewModel::onEmailChange,Modifier)

            Spacer(Modifier.height(10.dp))

            CustomTextField(stringResource(R.string.password), state.password, state.passwordError, viewModel::onPasswordChange,Modifier)

            Spacer(Modifier.height(10.dp))

            CustomTextField(stringResource(R.string.repeat_password), state.repeatPassword, state.confirmPasswordError, viewModel::onRepeatPasswordChange,Modifier)

            Spacer(Modifier.height(30.dp))

            Button(
                onClick = { viewModel.register() },
                shape = RoundedCornerShape(30.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 6.dp,
                    pressedElevation = 2.dp,
                ),
                modifier = Modifier
                    .height(60.dp)
                    .fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(R.string.confirm),
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.titleLarge)
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}
