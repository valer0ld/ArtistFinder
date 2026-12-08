package com.valer0ld.artistfinder.presentation.screens.forgot_password

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.valer0ld.artistfinder.presentation.components.ChildrenScreen
import com.valer0ld.artistfinder.presentation.components.CustomTextField
import com.valer0ld.artistfinder.presentation.viewmodel.ForgetPasswordViewModel
import kotlinx.coroutines.launch
import com.valer0ld.artistfinder.R
import com.valer0ld.artistfinder.presentation.screens.forgot_password.component.TextFieldWithButton

@Composable
fun SendCodeScreen(
    viewModel: ForgetPasswordViewModel,
    onBack: () -> Unit,
    onCodeVerified: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current


    ChildrenScreen(
        onBackArrow = onBack
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .pointerInput(Unit){
                    detectTapGestures {
                        focusManager.clearFocus()
                    }
                }
                .imePadding()
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(80.dp))

            Text(
                text = stringResource(R.string.password_recovery),
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(20.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                shadowElevation = 6.dp,
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Column(
                    modifier = Modifier.padding(15.dp),
                    verticalArrangement = Arrangement.SpaceEvenly,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {

                    Spacer(Modifier.height(20.dp))

                    TextFieldWithButton(
                        tFPlaceholder = stringResource(R.string.email),
                        tFValue = state.email,
                        tFError = state.emailError,
                        tFOnValueChanged = viewModel::onEmailChange,
                        bOnClick = viewModel::requestCode,
                        bText = if (state.isCodeSent) stringResource(R.string.send_code_again)
                        else stringResource(R.string.send_code)
                    )

                    Spacer(Modifier.height(30.dp))

                    TextFieldWithButton(
                        tFPlaceholder = stringResource(R.string.code_from_mail),
                        tFValue = state.code,
                        tFError = state.codeError,
                        tFOnValueChanged = viewModel::onCodeChange,
                        bOnClick = {
                            scope.launch {
                                if (viewModel.validateCode()) {
                                    onCodeVerified()
                                }
                            }
                        },
                        bText = stringResource(R.string.confirm_code),
                        enabled = state.isCodeSent
                    )

                    Spacer(Modifier.height(20.dp))

                }
            }
        }
    }
}