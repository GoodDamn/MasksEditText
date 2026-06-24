package ru.abat.kap.ui.key.key

import android.view.KeyEvent
import android.view.View

class APKeyNumber
: View.OnKeyListener {

    override fun onKey(
        v: View?,
        keyCode: Int,
        event: KeyEvent?
    ) = keyCode < KeyEvent.KEYCODE_0 || keyCode > KeyEvent.KEYCODE_9
}