package com.ssriteshdev.rbuds.ui

import android.content.Context
import com.ssriteshdev.rbuds.bluetooth.PhoneSpatial
import com.ssriteshdev.rbuds.protocol.AncModes
import com.ssriteshdev.rbuds.protocol.Capabilities
import com.ssriteshdev.rbuds.protocol.ModelCatalog
import com.ssriteshdev.rbuds.protocol.RowRules
import com.ssriteshdev.rbuds.protocol.Soundcore

/** The rows of the connected buds, for screens, the widget and the tiles. No Activity needed. */
object Rows {
    /**
     * The rows the buds' own answers support ([RowRules]). Nothing read yet = only the
     * unconditional rows; the last saved reply shows its rows until the fresh one arrives.
     */
    fun of(c: Context): Set<String> = if (Soundcore.active(c)) Soundcore.rows(c) else RowRules.rows(
        ModelCatalog.current(c)?.json,
        Capabilities.reply(c),
        Capabilities.commands(c),
        AncModes.of(c).slots().takeIf { it.isNotEmpty() },
        PhoneSpatial.supported(c),
        manual = ModelCatalog.manual(c) != null,
        gestures = !GestureModel.of(c).isEmpty,
        firmware = Capabilities.firmware(c),
        eqCustomRead = Capabilities.eqCustomRead(c)
    )
}
