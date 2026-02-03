package com.apamatesoft.infrastructure.ui.screen

import androidx.compose.runtime.Composable
import com.apamatesoft.infrastructure.ui.screen.home.HomeContent
import androidx.compose.ui.tooling.preview.Preview
import com.apamatesoft.infrastructure.ui.screen.home.HomeViewModel

/**
 * Preview for the HomeContent.
 * Located in the ui-catalog module.
 */
@Preview
@Composable
fun HomePreview() {
    HomeContent(
        state = HomeViewModel.State(isLoading = false),
        onAction = {}
    )
}
