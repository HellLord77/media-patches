package app.morphe.patches.klikktv.shared.patches.utils.ioUtils

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.matchSingle
import app.morphe.patcher.util.returnEarly

val getSharedPreferenceStringPatch =
    bytecodePatch {
        execute {
            GetSharedPreferenceStringFingerprint.matchSingle().method.returnEarly("{}")
        }
    }
