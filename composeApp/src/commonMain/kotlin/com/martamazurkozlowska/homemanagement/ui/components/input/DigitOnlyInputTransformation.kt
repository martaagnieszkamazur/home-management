package com.martamazurkozlowska.homemanagement.ui.components.input

import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer

class DigitOnlyInputTransformation : InputTransformation {

    override fun TextFieldBuffer.transformInput() {
        if (asCharSequence().contains('.') || asCharSequence().contains(',')) {
            revertAllChanges()
        }
    }
}