package se.nullable.flickboard.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.launch
import se.nullable.flickboard.model.Action
import se.nullable.flickboard.model.ActionCoordinates
import se.nullable.flickboard.model.layouts.EN_MESSAGEASE

@Composable
fun LayoutEditor(modifier: Modifier = Modifier) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val layout = remember { mutableStateOf(EN_MESSAGEASE) }
    val editableLayout = remember { derivedStateOf { layout.value.editable() } }
    val editedCoords = remember { mutableStateOf<ActionCoordinates?>(null) }
    val editedAction =
        remember { derivedStateOf { editedCoords.value?.let(layout.value.mainLayer::findAction) } }
    Box(modifier) {
        Column {
            Text("Custom layouts are EXPERIMENTAL.", fontWeight = FontWeight.Bold)
            Text("Not all keys are customizable yet, and everything is subject to change.")
            Text("Tap or flick to select a key, then select what it should do.")
            TextField(
                when (val ea = editedAction.value) {
                    is Action.Text -> ea.character
                    else -> ""
                },
                enabled = editedCoords.value != null,
                placeholder = {
                    if (editedCoords.value == null) {
                        Text("No key selected")
                    }
                },
                onValueChange = {
                    val l = layout.value
                    val coords = editedCoords.value
                    if (coords != null) {
                        layout.value = l.copy(
                            mainLayer = l.mainLayer.replaceAction(
                                coords,
                                when {
                                    it.isBlank() -> null
                                    else -> Action.Text(it.last().toString())
                                }
                            ),
                        )
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Keyboard(layout = editableLayout.value, onAction = {
                when {
                    it is Action.Editable && it.action is Action.Text? -> {
                        editedCoords.value = it.coords
                    }

                    else -> {
                        scope.launch {
                            snackbarHostState.currentSnackbarData?.dismiss()
                            snackbarHostState.showSnackbar("That action cannot currently be edited")
                        }
                    }
                }
            })
        }
        SnackbarHost(snackbarHostState)
    }
}

@Composable
@Preview
fun LayoutEditorPreview() {
    FlickBoardParent {
        Surface {
            LayoutEditor()
        }
    }
}