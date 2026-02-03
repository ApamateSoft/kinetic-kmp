package com.apamatesoft.infrastructure.ui.component.dialog

/**
 * State class for the InfoDialog component.
 * 
 * @property title Optional title text for the dialog.
 * @property message Optional message text for the dialog.
 * @property positiveButton Configuration for the confirmation button.
 * @property negativeButton Configuration for the dismissal button.
 * @property cancelable Whether the dialog can be dismissed by clicking outside.
 */
data class InfoDialogState(
    val title: String? = null,
    val message: String? = null,
    val positiveButton: Button? = null,
    val negativeButton: Button? = null,
    val cancelable: Boolean = true
) {
    /**
     * Button configuration for the InfoDialog.
     * 
     * @property text The text to display on the button.
     * @property onClick The callback to execute when the button is clicked.
     */
    data class Button(
        val text: String? = null,
        val onClick: (() -> Unit)? = null
    )
}
