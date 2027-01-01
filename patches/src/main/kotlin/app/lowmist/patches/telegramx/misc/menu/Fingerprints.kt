package app.lowmist.patches.telegramx.misc.menu

import app.lowmist.patches.shared.Constants.EXTENSION_PACKAGE
import app.morphe.patcher.Fingerprint
import app.morphe.patcher.InstructionLocation.MatchAfterWithin
import app.morphe.patcher.methodCall
import app.morphe.patcher.resource.ResourceType
import app.morphe.patcher.resourceLiteral

internal const val MENU_EXTENSION_CLASS = "$EXTENSION_PACKAGE/menu/MenuHook;"

/**
 * Creates the menu in the top right corner of a chat. "Direct messages" is the last item, and after
 * it the ids and titles of the items are used to open the menu.
 */
internal object ShowChatMenuFingerprint : Fingerprint(
    returnType = "V",
    filters = listOf(
        resourceLiteral(ResourceType.ID, "btn_openDirectMessages"),
        resourceLiteral(ResourceType.STRING, "DirectMessages", location = MatchAfterWithin(3)),
        methodCall(
            returnType = "V",
            parameters = listOf("[I", "[Ljava/lang/String;"),
            location = MatchAfterWithin(10)
        )
    )
)

/**
 * Called when an item of the menu is pressed. The parameter is the id of the item.
 */
internal object ChatMenuItemPressedFingerprint : Fingerprint(
    classFingerprint = ShowChatMenuFingerprint,
    returnType = "V",
    parameters = listOf("I"),
    filters = listOf(
        resourceLiteral(ResourceType.ID, "btn_showPinnedMessage")
    )
)

/**
 * Called when a button at the top of a profile is pressed. Creates the menu of a person, and "Open cloud chat" is the
 * last item.
 */
internal object ShowProfileMenuFingerprint : Fingerprint(
    returnType = "V",
    filters = listOf(
        resourceLiteral(ResourceType.ID, "more_btn_cloudChat"),
        resourceLiteral(ResourceType.STRING, "OpenCloudChat", location = MatchAfterWithin(3)),
        methodCall(
            returnType = "V",
            parameters = listOf("[I", "[Ljava/lang/String;"),
            location = MatchAfterWithin(10)
        )
    )
)

/**
 * Called when an item of the menu is pressed. The parameter is the id of the item.
 */
internal object ProfileMenuItemPressedFingerprint : Fingerprint(
    classFingerprint = ShowProfileMenuFingerprint,
    returnType = "V",
    parameters = listOf("I"),
    filters = listOf(
        resourceLiteral(ResourceType.ID, "more_btn_cloudChat")
    )
)

internal object AddMenuItemsExtensionFingerprint : Fingerprint(
    definingClass = MENU_EXTENSION_CLASS,
    name = "addItems"
)
