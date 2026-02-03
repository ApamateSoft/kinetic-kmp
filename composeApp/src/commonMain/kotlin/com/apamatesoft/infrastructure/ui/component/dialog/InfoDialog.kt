package com.apamatesoft.infrastructure.ui.component.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.window.DialogProperties

import org.jetbrains.compose.resources.stringResource
import kinetic.composeapp.generated.resources.Res
import kinetic.composeapp.generated.resources.info_dialog_confirm
import kinetic.composeapp.generated.resources.info_dialog_cancel

/**
 * A centralized information dialog component.
 * 
 * @param show Boolean flag to control visibility.
 * @param onDismiss Callback called when the dialog should be dismissed.
 * @param state The state configuration for the dialog content.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoDialog(
    show: Boolean,
    onDismiss: () -> Unit,
    state: InfoDialogState
) {
    if (!show) return
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { 
            state.title?.let { Text(it) } 
        },
        text = { 
            state.message?.let { Text(it) } 
        },
        confirmButton = {
            state.positiveButton?.let { button ->
                TextButton(
                    onClick = {
                        button.onClick?.invoke()
                        onDismiss()
                    }
                ) {
                    Text(button.text ?: stringResource(Res.string.info_dialog_confirm))
                }
            }
        },
        dismissButton = {
            state.negativeButton?.let { button ->
                TextButton(
                    onClick = {
                        button.onClick?.invoke()
                        onDismiss()
                    }
                ) {
                    Text(button.text ?: stringResource(Res.string.info_dialog_cancel))
                }
            }
        },
        properties = DialogProperties(
            dismissOnClickOutside = state.cancelable
        )
    )
}
