package ru.abat.kap.ui.ip

import android.content.Context
import android.graphics.Color
import android.graphics.Paint
import android.text.InputType
import android.util.AttributeSet
import android.view.Gravity
import android.view.inputmethod.EditorInfo
import androidx.appcompat.widget.AppCompatEditText
import androidx.appcompat.widget.AppCompatTextView
import androidx.appcompat.widget.LinearLayoutCompat
import good.damn.masksedittext.APFormatUnsignedByte
import good.damn.masksedittext.watcher.APWatcherTextRightState
import ru.abat.kap.ui.key.key.APKeyNumber
import kotlin.math.roundToInt

class APEditTextIPv4(
    context: Context,
    attributeSet: AttributeSet?
): LinearLayoutCompat(
    context,
    attributeSet
) {
    private val mPaintText = Paint()

    private val mFormatByte = APFormatUnsignedByte()
    private val editTexts = Array(4) {
        APMIP(
            AppCompatEditText(
                context
            ).apply {
                gravity = Gravity.CENTER_HORIZONTAL

                inputType = InputType.TYPE_CLASS_NUMBER
                imeOptions = EditorInfo.IME_ACTION_NEXT

                onFocusChangeListener = mFormatByte
                minLines = 1
                maxLines = 1

                setOnKeyListener(
                    APKeyNumber()
                )

                addTextChangedListener(
                    APWatcherTextRightState(
                        this,
                        "",
                        3
                    )
                )
            },
            AppCompatTextView(
                context
            ).apply {
                text = "."
                gravity = Gravity.BOTTOM
            }
        )


    }

    constructor(
        context: Context
    ): this(
        context,
        null
    )

    init {
        orientation = HORIZONTAL
        val textSize = 15f

        val density = resources.displayMetrics.density
        mPaintText.textSize = textSize * density

        val calculatedTextWidth = mPaintText.measureText(
            "255."
        ).roundToInt()

        val textColor = Color.YELLOW

        editTexts {
            it.editText.textSize = textSize
            it.dot.textSize = textSize

            it.editText.setTextColor(
                textColor
            )

            it.dot.setTextColor(
                textColor
            )

            addView(
                it.editText,
                calculatedTextWidth,
                -1
            )

            addView(
                it.dot,
                -2,
                -1
            )
        }
    }

    private inline fun editTexts(
        action: (APMIP) -> Unit
    ) {
        editTexts.forEach {
            action(it)
        }
    }

    private data class APMIP(
        val editText: AppCompatEditText,
        val dot: AppCompatTextView
    )
}