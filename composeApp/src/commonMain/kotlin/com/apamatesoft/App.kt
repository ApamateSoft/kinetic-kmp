package com.apamatesoft

import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinContext
import org.koin.compose.koinInject
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.PermissionsController

import com.apamatesoft.infrastructure.ui.navigation.Navigation
import com.apamatesoft.infrastructure.ui.component.dialog.InfoDialogProvider
import com.apamatesoft.infrastructure.ui.theme.KineticTheme

@Composable
@Preview
fun App() {
    KoinContext {
        val permissionsController: PermissionsController = koinInject()
        // Bind PermissionsController to the current composition
        BindEffect(permissionsController)
        
        KineticTheme {
            InfoDialogProvider {
                Navigation()
            }
        }
    }
}