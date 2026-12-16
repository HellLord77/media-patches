package app.morphe.patches.docubay.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_DOCUBAY =
        Compatibility(
            packageName = "com.epic.docubay",
            name = "DocuBay",
            apkFileType = ApkFileType.APKS,
            appIconColor = 0xF22233,
            signatures = setOf("4cf1fc138d8f115aa5ac856fb9464e6fc12a9503aac87dbf882f10c7415d3f06"),
            targets = listOf(AppTarget(version = "1.1.140", versionCode = 210, minSdk = 24)),
        )
}
