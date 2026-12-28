package com.ssriteshdev.rbuds.ui

import android.app.Activity

/** No external issue tracker is configured. */
object CaptureAsk {
    fun show(activity: Activity, done: () -> Unit) {
        done()
    }
}
