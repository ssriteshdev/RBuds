package com.ssriteshdev.rbuds.ui

import android.app.Activity
import android.os.Build
import android.os.Bundle

/** Receives `VOICE_COMMAND` from the buds in an isolated, invisible task so RBuds never comes to the foreground. */
class AssistantGestureActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        noTransition()
        AssistantGesture.run(this) {
            noTransition()
            finish()
        }
    }

    private fun noTransition() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(OVERRIDE_TRANSITION_OPEN, 0, 0)
            overrideActivityTransition(OVERRIDE_TRANSITION_CLOSE, 0, 0)
        } else {
            @Suppress("DEPRECATION")
            overridePendingTransition(0, 0)
        }
    }
}
