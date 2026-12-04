package app.morphe.patches.bongobd.content

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.matchSingle
import app.morphe.patcher.util.returnEarly
import app.morphe.patches.bongobd.shared.Constants.COMPATIBILITY_BONGO
import app.morphe.patches.bongobd.shared.moprhe.com.bongo.bongobd.view.model.pages.PageModelExtensionsKt

@Suppress("unused")
val freeContentPatch =
    bytecodePatch(
        name = "Free content",
        description = "Marks content as free.",
        default = true,
    ) {
        compatibleWith(COMPATIBILITY_BONGO)

        execute {
            PageModelExtensionsKt.IsPaidFingerprint
                .matchSingle()
                .method
                .returnEarly(false)
        }
    }
