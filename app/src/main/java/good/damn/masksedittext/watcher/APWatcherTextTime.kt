package good.damn.masksedittext.watcher

import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.widget.AppCompatEditText
import kotlin.math.min

class APWatcherTextTime(
    private val editText: AppCompatEditText
): TextWatcher {

    companion object {
        private const val INDEX_CHAR = 2
        private const val CHAR = ":"
    }

    private var mIsUpdating = false

    private val mRegexNumber = Regex(
        "\\D"
    )

    private var mPreviousSelection = 0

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

        var selectedIndex = editText.selectionStart
        val formatted = StringBuilder()

        for (i in 0 until 4) {
            if (i == INDEX_CHAR) {
                formatted.append(
                    CHAR
                )
            }

            formatted.append(
                if (i < cleanString.length)
                    cleanString[i]
                else 0
            )
        }

        if (selectedIndex == INDEX_CHAR+1) {
            if (mPreviousSelection < selectedIndex) {
                selectedIndex++
            } else {
                selectedIndex--
            }
        }

        mPreviousSelection = selectedIndex


        editText.apply {
            setText(
                formatted.toString()
            )

            setSelection(
                min(
                    selectedIndex,
                    formatted.length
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