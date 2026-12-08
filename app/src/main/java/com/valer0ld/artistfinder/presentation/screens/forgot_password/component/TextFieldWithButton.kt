package com.valer0ld.artistfinder.presentation.screens.forgot_password.component

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.valer0ld.artistfinder.domain.validation.error_enums.ErrorEnums
import com.valer0ld.artistfinder.presentation.components.CustomTextField


@Composable
fun TextFieldWithButton(
    tFPlaceholder: String,
    tFValue: String,
    tFError: ErrorEnums?,
    tFOnValueChanged: (String)->Unit,
    bOnClick: ()->Unit,
    bText: String,
    enabled: Boolean = true
){
    CustomTextField(
        placeholder = tFPlaceholder,
        message = tFValue,
        error = tFError,
        onValueChanged = tFOnValueChanged,
        isEnabled = enabled
    )

    Spacer(Modifier.height(10.dp))

    Button(
        onClick = bOnClick,
        shape = RoundedCornerShape(30.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 2.dp,
        ),
        modifier = Modifier
            .height(60.dp)
            .fillMaxWidth(),
        enabled = enabled
    ) {
        Text(
            text = bText,
            color = MaterialTheme.colorScheme.onPrimary,
            style = MaterialTheme.typography.titleLarge
        )
    }
}