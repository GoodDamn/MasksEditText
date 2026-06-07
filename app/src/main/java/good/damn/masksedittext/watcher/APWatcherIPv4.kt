package good.damn.masksedittext.watcher

import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.util.PatternsCompat
import kotlin.math.min

class APWatcherIPv4(
    private val editText: AppCompatEditText
): TextWatcher {

    companion object {
        private const val TAG = "APWatcherIPv4"
    }

    private var mIsUpdating = false

    private val mPattern = PatternsCompat.IP_ADDRESS

    private var mPreviousText: CharSequence? = "0.0.0.0"

    override fun afterTextChanged(
        s: Editable?
    ) {
        if (mIsUpdating) {
            return
        }
        mIsUpdating = true

        s ?: return

        val selectionIndex = editText.selectionStart
        Log.d(TAG, "afterTextChanged: $mPreviousText;;;;;;$s")
        if (!mPattern.matcher(s).matches()) {
            editText.apply {
                setText(
                    mPreviousText
                )

                setSelection(
                    selectionIndex
                )
            }
            mIsUpdating = false
            return
        }

        mPreviousText = s
        editText.apply {
            setText(
                s
            )

            setSelection(
                selectionIndex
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