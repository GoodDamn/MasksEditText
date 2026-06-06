package good.damn.masksedittext.watcher

import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.widget.AppCompatEditText
import kotlin.math.min

class APWatcherTextRightState(
    private val editText: AppCompatEditText,
    private val rightText: String,
    private val maxLength: Int
): TextWatcher {

    private var mIsUpdating = false

    private val mRegexNumber = Regex(
        "\\D"
    )

    override fun afterTextChanged(
        s: Editable?
    ) {
        if (mIsUpdating) {
            return
        }
        mIsUpdating = true

        s ?: return

        val cleanString = s.replace(
            mRegexNumber,
            ""
        )

        val selectedIndex = editText.selectionStart

        val formatted = StringBuilder()

        for (i in 0 until min(cleanString.length, maxLength)) {
            formatted.append(
                cleanString[i]
            )
        }

        formatted.append(
            rightText
        )

        editText.apply {
            setText(
                formatted.toString()
            )

            setSelection(
                min(
                    selectedIndex,
                    maxLength
                )
            )
        }

        mIsUpdating = false
    }

    override fun beforeTextChanged(
        s: CharSequence?,
        start: Int,
        count: Int,
        after: Int
    ) = Unit

    override fun onTextChanged(
        s: CharSequence?,
        start: Int,
        before: Int,
        count: Int
    ) = Unit
}