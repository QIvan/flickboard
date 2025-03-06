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
        centerCenter = Action.Text("a"),
        bottomCenter = Action.Text("ä"),
        bottomRight = Action.Text("v"),
    ),
    topCenter = Key(
        centerCenter = Action.Text("n"),
        bottomCenter = Action.Text("l"),
    ),
    topRight = Key(
        centerCenter = Action.Text("i"),
        bottomLeft = Action.Text("x"),
    ),
    centerLeft = Key(
        topCenter = Action.Text("ü"),
        centerCenter = Action.Text("h"),
        centerRight = Action.Text("k"),
        bottomCenter = Action.Text("ö"),
    ),
    centerCenter = Key(
        centerCenter = Action.Text("d"),
        topLeft = Action.Text("q"),
        topCenter = Action.Text("u"),
        topRight = Action.Text("p"),
        centerLeft = Action.Text("c"),
        centerRight = Action.Text("b"),
        bottomLeft = Action.Text("g"),
        bottomCenter = Action.Text("o"),
        bottomRight = Action.Text("j"),
    ),
    centerRight = Key(
        centerCenter = Action.Text("r"),
        centerLeft = Action.Text("m"),
    ),
    bottomLeft = Key(
        centerCenter = Action.Text("t"),
        topRight = Action.Text("y"),
        bottomCenter = Action.Text("ß"),
        // TODO do it this way or a separate layout/layer for shifted?
        shift = Key(bottomCenter = Action.Text("ẞ")),
    ),
    bottomCenter = Key(
        centerCenter = Action.Text("e"),
        topCenter = Action.Text("w"),
        centerRight = Action.Text("z"),
    ),
    bottomRight = Key(
        centerCenter = Action.Text("s"),
        topLeft = Action.Text("f"),
    ),
)
// TODO do it this way or shift for each key individually?
val DE_MESSAGE_LAYOUT_SHIFT = AbstractLayout(
    bottomLeft = Key(bottomCenter = Action.Text("ẞ")),
)

// TODO referenced in tests or whatever; remove
val DE_MESSAGEASE_MAIN_LAYER = DE_MESSAGEASE_ABSTRACT_LAYOUT.toLayer()

val DE_MESSAGEASE = Layout(
    mainLayer = DE_MESSAGEASE_MAIN_LAYER,
    controlLayer = CONTROL_MESSAGEASE_LAYER,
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
