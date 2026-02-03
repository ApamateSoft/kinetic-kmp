package com.apamatesoft.infrastructure.ui.component.dialog

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * CompositionLocal to provide and access the [InfoDialogController].
 */
val LocalInfoDialogController = staticCompositionLocalOf<InfoDialogController> {
    error("InfoDialogController not provided")
}

/**
 * Controller class to manage the state and visibility of the [InfoDialog].
 */
class InfoDialogController {
    var state by mutableStateOf<InfoDialogState?>(null)
        private set

    /**
     * Shows a dialog with the provided [state].
     */
    fun show(state: InfoDialogState) {
        this.state = state
    }

    /**
     * Dismisses the currently displayed dialog.
     */
    fun dismiss() {
        state = null
    }
}

/**
 * Provider component that handles the dialog visibility and provides the [LocalInfoDialogController].
 * 
 * @param content The composable content to wrap.
 */
@Composable
fun InfoDialogProvider(
    content: @Composable () -> Unit
) {
    val controller = remember { InfoDialogController() }

    CompositionLocalProvider(LocalInfoDialogController provides controller) {
        content()
        controller.state?.let { state ->
            InfoDialog(
                show = true,
                state = state,
                onDismiss = controller::dismiss
            )
        }
    }
}
