package app.morphe.patches.docubay.content

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.methodCall
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.matchAllMethodIndicesForEach
import app.morphe.patcher.util.matchSingle
import app.morphe.patches.docubay.shared.Constants.COMPATIBILITY_DOCUBAY
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction11n
import com.android.tools.smali.dexlib2.builder.instruction.BuilderInstruction21c
import com.android.tools.smali.dexlib2.iface.instruction.RegisterRangeInstruction
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import com.android.tools.smali.dexlib2.immutable.reference.ImmutableStringReference

val accessContentPatch =
    patch(
        name = "Access content",
        description = "Enables access to content.",
        default = true,
    ) {
        compatibleWith(COMPATIBILITY_DOCUBAY)

        execute {
            CommonUserRequestUserIdFieldAccessFingerprint.matchAllMethodIndicesForEach {
                val instruction = getInstruction<TwoRegisterInstruction>(it)

                addInstruction(
                    it,
                    BuilderInstruction11n(Opcode.CONST_4, instruction.registerA, 0),
                )
            }

            ContentsPlayUrlFingerprint.matchSingle().originalMethod.apply {
                val parameterIndex =
                    parameters.indexOfFirst { parameter ->
                        parameter.annotations
                            .flatMap { it.elements }
                            .any { it.value.toString() == "\"version\"" }
                    }

                Fingerprint(filters = listOf(methodCall(this))).matchAllMethodIndicesForEach {
                    val instruction = getInstruction<RegisterRangeInstruction>(it)

                    addInstruction(
                        it,
                        BuilderInstruction21c(
                            Opcode.CONST_STRING,
                            instruction.startRegister + parameterIndex + 1,
                            ImmutableStringReference(""),
                        ),
                    )
                }
            }
        }
    }
