package se.nullable.flickboard.model.layouts

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import se.nullable.flickboard.model.AbstractLayout
import se.nullable.flickboard.model.Action
import se.nullable.flickboard.model.Direction
import se.nullable.flickboard.model.Key
import se.nullable.flickboard.model.KeyM
import se.nullable.flickboard.model.Layer
import se.nullable.flickboard.model.Layout
import se.nullable.flickboard.ui.KeyboardLayoutPreview

val DE_MESSAGEASE_ABSTRACT_LAYOUT = AbstractLayout(
    topLeft = Key(
        center = Action.Text("a"),
        bottom = Action.Text("ä"),
        bottomRight = Action.Text("v"),
    ),
    topCenter = Key(
        center = Action.Text("n"),
        bottom = Action.Text("l"),
    ),
    topRight = Key(
        center = Action.Text("i"),
        bottomLeft = Action.Text("x"),
    ),
    centerLeft = Key(
        top = Action.Text("ü"),
        center = Action.Text("h"),
        right = Action.Text("k"),
        bottom = Action.Text("ö"),
    ),
    centerCenter = Key(
        center = Action.Text("d"),
        topLeft = Action.Text("q"),
        top = Action.Text("u"),
        topRight = Action.Text("p"),
        left = Action.Text("c"),
        right = Action.Text("b"),
        bottomLeft = Action.Text("g"),
        bottom = Action.Text("o"),
        bottomRight = Action.Text("j"),
    ),
    centerRight = Key(
        center = Action.Text("r"),
        left = Action.Text("m"),
    ),
    bottomLeft = Key(
        center = Action.Text("t"),
        topRight = Action.Text("y"),
        bottom = Action.Text("ß"),
        // TODO do it this way or a separate layout/layer for shifted?
        shift = Key(bottom = Action.Text("ẞ")),
    ),
    bottomCenter = Key(
        center = Action.Text("e"),
        top = Action.Text("w"),
        right = Action.Text("z"),
    ),
    bottomRight = Key(
        center = Action.Text("s"),
        topLeft = Action.Text("f"),
    ),
)
// TODO do it this way or shift for each key individually?
val DE_MESSAGE_LAYOUT_SHIFT = AbstractLayout(
    bottomLeft = Key(bottom = Action.Text("ẞ")),
)

// TODO referenced in tests or whatever; remove
val DE_MESSAGEASE_MAIN_LAYER = DE_MESSAGEASE_ABSTRACT_LAYOUT.toLayer()

val DE_MESSAGEASE = Layout(
    mainLayer = DE_MESSAGEASE_MAIN_LAYER, // TODO make optional
    // controlLayer = CONTROL_MESSAGEASE_LAYER,
    controlLayout = CONTROL_MESSAGEASE_ABSTRACT,
    abstractLayout = DE_MESSAGEASE_ABSTRACT_LAYOUT,
)

@Composable
@Preview
fun DeKeyboardPreview() {
    KeyboardLayoutPreview(layout = Layout(DE_MESSAGEASE_MAIN_LAYER))
}

@Composable
@Preview
fun DeFullKeyboardPreview() {
    KeyboardLayoutPreview(layout = DE_MESSAGEASE)
}
