package good.damn.masksedittext

import android.view.View
import androidx.appcompat.widget.AppCompatEditText

class APFormatUnsignedByte
: View.OnFocusChangeListener {

    override fun onFocusChange(
        v: View?,
        hasFocus: Boolean
    ) {
        val editText = v as? AppCompatEditText
            ?: return

        val text = editText.text?.toString()
        if (text == null || text.isBlank()) {
            return
        }

        val number = text.toIntOrNull()

        if (number == null) {
            editText.setText("")
            return
        }

        if (number > 255) {
            editText.setText("255")
            return
        }

        if (number < 0) {
            editText.setText("0")
            return
        }

        // trim zeros on start
        editText.setText(
            number.toString()
        )
    }

}