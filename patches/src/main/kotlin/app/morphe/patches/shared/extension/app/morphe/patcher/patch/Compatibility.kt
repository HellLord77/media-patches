package app.morphe.patches.shared.extension.app.morphe.patcher.patch

import app.morphe.patcher.patch.Compatibility

@Deprecated("")
fun Compatibility.compatibleWith(version: String): Boolean = targets.any { target -> target.version == version }

@Deprecated("")
fun Compatibility.compatibleWith(versionCode: Int): Boolean =
    targets.any { target -> target.versionCodes?.containsValue(versionCode) ?: false }
