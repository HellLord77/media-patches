package app.morphe.patches.iscreen.ads

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.matchSingle
import app.morphe.patcher.util.returnEarly
import app.morphe.patches.iscreen.shared.Constants.COMPATIBILITY_ISCREEN
import app.morphe.patches.iscreen.shared.morphe.com.rockstreamer.iscreen.util.PreferenceUtil

@Suppress("unused")
val hideAdsPatch =
    bytecodePatch(
        name = "Hide ads",
        description = "Hides all ads from app.",
        default = false,
    ) {
        compatibleWith(COMPATIBILITY_ISCREEN)

        execute {
            PreferenceUtil.IsVastShowFingerprint
                .matchSingle()
                .method
                .returnEarly(false)
            PreferenceUtil.IsBannerAdsShowFingerprint
                .matchSingle()
                .method
                .returnEarly(false)
        }
    }
