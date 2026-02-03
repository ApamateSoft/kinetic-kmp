package com.apamatesoft.infrastructure.ui.screen.history

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

/**
 * Preview for the HistoryContent.
 * Located in the ui-catalog module.
 */
@Preview
@Composable
fun HistoryPreview() {
    HistoryContent(
        state = HistoryViewModel.State(
            isLoading = false,
            routes = emptyList() // Can add mock routes here
        ),
        onAction = {},
        onBackClick = {}
    )
}
