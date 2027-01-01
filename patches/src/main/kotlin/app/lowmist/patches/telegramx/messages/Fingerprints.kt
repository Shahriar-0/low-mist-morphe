package app.lowmist.patches.telegramx.messages

import app.lowmist.patches.shared.Constants.EXTENSION_PACKAGE
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.resource.ResourceType
import app.morphe.patcher.resourceLiteral
import com.android.tools.smali.dexlib2.Opcode

internal const val MESSAGE_SECONDS_EXTENSION_CLASS = "$EXTENSION_PACKAGE/messages/MessageSecondsPatch;"

/**
 * Creates the text with the time of a message. It can have the author of a post or "imported" before the time.
 */
internal object CreateMessageTimeFingerprint : Fingerprint(
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
    filters = listOf(
        resourceLiteral(ResourceType.STRING, "ImportedSign"),
        resourceLiteral(ResourceType.STRING, "failed"),
        methodCall(
            opcode = Opcode.INVOKE_STATIC,
            returnType = "Ljava/lang/String;",
            parameters = listOf("J", "Ljava/util/concurrent/TimeUnit;")
        )
    )
)

internal object FormatOriginalTimeExtensionFingerprint : Fingerprint(
    definingClass = MESSAGE_SECONDS_EXTENSION_CLASS,
    name = "formatOriginalTime"
)
