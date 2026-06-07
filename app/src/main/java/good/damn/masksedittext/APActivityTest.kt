package good.damn.masksedittext

import android.os.Bundle
import android.text.TextWatcher
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatEditText
import androidx.appcompat.widget.LinearLayoutCompat
import good.damn.masksedittext.watcher.APWatcherIPv4
import good.damn.masksedittext.watcher.APWatcherTextRightState
import good.damn.masksedittext.watcher.APWatcherTextTime

class APActivityTest
: AppCompatActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(
            savedInstanceState
        )

        val context = this

        setContentView(
            LinearLayoutCompat(
                context
            ).apply {
                orientation = LinearLayoutCompat.VERTICAL
                addWatcherText {
                    APWatcherTextTime(
                        it
                    )
                }

                addWatcherTextRight(
                    " sec.",
                    3
                )

                addWatcherTextRight(
                    " %",
                    3
                )


                addWatcherTextRight(
                    " ml.",
                    3
                )


                addWatcherTextRight(
                    " C",
                    3
                )

                addWatcherText {
                    it.setText(
                        "0.0.0.0"
                    )
                    APWatcherIPv4(
                        it
                    )
                }
            }
        )
    }

    private inline fun LinearLayoutCompat.addWatcherText(
        textWatcher: (AppCompatEditText) -> TextWatcher
    ) = addView(
        AppCompatEditText(
            context
        ).apply {
            textSize = 18f

            addTextChangedListener(
                textWatcher(
                    this
                )
            )

            layoutParams = LinearLayout.LayoutParams(
                -1,
                -2
            )
        }
    )

    private inline fun LinearLayoutCompat.addWatcherTextRight(
        rightText: String,
        maxLength: Int
    ) = addWatcherText {
        APWatcherTextRightState(
            it,
            rightText,
            maxLength
        )
    }

}