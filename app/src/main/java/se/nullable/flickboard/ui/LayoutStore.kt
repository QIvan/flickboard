package se.nullable.flickboard.ui

import android.content.Context
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.neverEqualPolicy
import se.nullable.flickboard.model.Layout
import se.nullable.flickboard.model.layouts.DE_MESSAGEASE
import se.nullable.flickboard.model.layouts.EN_DE_MESSAGEASE
import se.nullable.flickboard.model.layouts.EN_MESSAGEASE
import se.nullable.flickboard.model.layouts.ES_MESSAGEASE
import se.nullable.flickboard.model.layouts.RU_MESSAGEASE
import se.nullable.flickboard.model.layouts.SV_DE_MESSAGEASE
import se.nullable.flickboard.model.layouts.SV_MESSAGEASE
import se.nullable.flickboard.model.layouts.UK_MESSAGEASE

class LayoutStore(private val context: Context) {
    private val notifier = mutableStateOf(Unit, neverEqualPolicy())
    val layouts: State<List<NamedLayout>> = derivedStateOf { PredefinedLayouts.entries.map { it.layout } }

    fun saveLayout(layout: NamedLayout) {
//        val labelFile = context.filesDir.resolve("layouts/${layout.label}")
//        labelFile.parentFile?.mkdirs()
//        labelFile.writeText()
    }
}

data class NamedLayout(override val label: String, val layout: Layout) : Labeled

enum class PredefinedLayouts(val layout: NamedLayout) : Labeled {
    English(NamedLayout("English (MessagEase)", EN_MESSAGEASE)),
    German(NamedLayout("German (MessagEase)", DE_MESSAGEASE)),
    GermanEnglish(NamedLayout("German/English (MessagEase)", EN_DE_MESSAGEASE)),
    Russian(NamedLayout("Russian (MessagEase)", RU_MESSAGEASE)),
    Spanish(NamedLayout("Spanish (MessagEase)", ES_MESSAGEASE)),
    Swedish(NamedLayout("Swedish (MessagEase)", SV_MESSAGEASE)),
    SwedishDE(NamedLayout("Swedish (MessagEase, German-style)", SV_DE_MESSAGEASE)),
    Ukrainian(NamedLayout("Ukrainian (MessagEase)", UK_MESSAGEASE));

    override val label: String = layout.label
}
