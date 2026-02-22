package com.example.lab2mobile.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import com.example.lab2mobile.R

@Composable
fun Controller(
    canPrev: Boolean,
    canNext: Boolean,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
    isTablet: Boolean = false,
    centered: Boolean = false,
    buttonWidth: Dp? = null
) {
    val btnHeight: Dp = dimensionResource(id = R.dimen.controller_button_height)
    val spacing = if (isTablet) dimensionResource(id = R.dimen.controller_button_spacing) * 1.5f
    else dimensionResource(id = R.dimen.controller_button_spacing)

    val horizontalArrangement =
        if (centered) Arrangement.Center else Arrangement.spacedBy(spacing)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = dimensionResource(id = R.dimen.padding_small)),
        horizontalArrangement = horizontalArrangement,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (buttonWidth != null && centered) {
            Button(
                onClick = onPrev,
                enabled = canPrev,
                modifier = Modifier
                    .width(buttonWidth)
                    .height(btnHeight)
                    .padding(vertical = dimensionResource(R.dimen.padding_zero)),
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.purple_500))
            ) {
                Text(
                    text = stringResource(id = R.string.btn_previous),
                    modifier = Modifier.padding(vertical = dimensionResource(R.dimen.padding_zero))
                )
            }
        } else {
            Button(
                onClick = onPrev,
                enabled = canPrev,
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = dimensionResource(R.dimen.padding_zero)),
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.purple_500))
            ) {
                Text(
                    text = stringResource(id = R.string.btn_previous),
                    modifier = Modifier.padding(vertical = dimensionResource(R.dimen.padding_zero))
                )
            }
        }

        if (buttonWidth != null && centered) {
            Button(
                onClick = onNext,
                enabled = canNext,
                modifier = Modifier
                    .width(buttonWidth)
                    .height(btnHeight)
                    .padding(vertical = dimensionResource(R.dimen.padding_zero)),
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.teal_200))
            ) {
                Text(
                    text = stringResource(id = R.string.btn_next),
                    modifier = Modifier.padding(vertical = dimensionResource(R.dimen.padding_zero))
                )
            }
        } else {
            Button(
                onClick = onNext,
                enabled = canNext,
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = dimensionResource(R.dimen.padding_zero)),
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.teal_200))
            ) {
                Text(
                    text = stringResource(id = R.string.btn_next),
                    modifier = Modifier.padding(vertical = dimensionResource(R.dimen.padding_zero))
                )
            }
        }
    }
}
