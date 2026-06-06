package good.damn.masksedittext

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatEditText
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
            AppCompatEditText(
                context
            ).apply {
                textSize = 18.0f

                addTextChangedListener(
                    APWatcherTextTime(
                        this,
                    )
                )
            }
        )
    }

}