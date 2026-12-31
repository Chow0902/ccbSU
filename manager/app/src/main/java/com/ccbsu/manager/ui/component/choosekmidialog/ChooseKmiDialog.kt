package com.ccbsu.manager.ui.component.choosekmidialog

import androidx.compose.runtime.Composable
import com.ccbsu.manager.ui.LocalUiMode
import com.ccbsu.manager.ui.UiMode

@Composable
fun ChooseKmiDialog(
    show: Boolean,
    onDismissRequest: () -> Unit,
    onSelected: (String?) -> Unit
) {
    when (LocalUiMode.current) {
        UiMode.Miuix -> ChooseKmiDialogMiuix(show, onDismissRequest, onSelected)
        UiMode.Material -> ChooseKmiDialogMaterial(show, onDismissRequest, onSelected)
    }
}