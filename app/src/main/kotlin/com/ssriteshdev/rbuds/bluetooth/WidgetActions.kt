package com.ssriteshdev.rbuds.bluetooth

/** Action strings broadcast between the widget receiver, provider, and service. */
object WidgetActions {
    const val ACTION_NOOP       = "com.ssriteshdev.rbuds.action.NOOP"
    const val ACTION_ANC_SELECT = "com.ssriteshdev.rbuds.action.ANC_SELECT"
    const val ACTION_GAME_TOGGLE = "com.ssriteshdev.rbuds.action.GAME_TOGGLE"
    /** Controls page: a feature button (WidgetSettings.FEATURE_BUTTONS), the `0x0403` id in [EXTRA_FEATURE]. */
    const val ACTION_FEATURE_TOGGLE = "com.ssriteshdev.rbuds.action.FEATURE_TOGGLE"
    const val EXTRA_FEATURE = "feature"
    /** The equalizer preset [EXTRA_EQ]. */
    const val ACTION_EQ_SELECT = "com.ssriteshdev.rbuds.action.EQ_SELECT"
    const val EXTRA_EQ = "eq"
    /** Touch lock on or off ([TouchLock]). */
    const val ACTION_TOUCH_LOCK = "com.ssriteshdev.rbuds.action.TOUCH_LOCK"
    /**
     * Controls page: a quick button, target in [EXTRA_ANC_TARGET]. "anc" opens the
     * level picker; "trans" / "adapt" / "off" select that mode, or Off when it is the current one.
     */
    const val ACTION_QUICK      = "com.ssriteshdev.rbuds.action.QUICK"

    /** Widget background tap: carries the page a double tap switches to; a single tap does nothing. */
    const val ACTION_OPEN_APP   = "com.ssriteshdev.rbuds.action.OPEN_APP"

    const val EXTRA_ANC_TARGET = "anc_target"
    /** True on a pick from the "cycle" button: the widget keeps the controls page. */
    const val EXTRA_CYCLE = "cycle"
    /**
     * The 2x2 page to switch to. It marks a double-tap
     * wrapped tap: the receiver waits for a second tap before running the action.
     */
    const val EXTRA_PAGE = "page"
}
