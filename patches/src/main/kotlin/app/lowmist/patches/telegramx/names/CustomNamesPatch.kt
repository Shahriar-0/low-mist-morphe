package app.lowmist.patches.telegramx.names

import app.lowmist.patches.shared.Constants.COMPATIBILITY_TELEGRAM_X
import app.lowmist.patches.shared.Constants.EXTENSION_PACKAGE
import app.lowmist.patches.telegramx.misc.settings.addId
import app.lowmist.patches.telegramx.misc.settings.addSetting
import app.lowmist.patches.telegramx.misc.settings.addStrings
import app.lowmist.patches.telegramx.misc.settings.settingsPatch
import app.lowmist.patches.telegramx.misc.tdlib.addTdlibInterceptor
import app.lowmist.patches.telegramx.misc.tdlib.tdlibHookPatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.registersUsed

private const val EXTENSION_CLASS = "$EXTENSION_PACKAGE/names/CustomNamesPatch;"
private const val CHAT_CLASS = $$"Lorg/drinkless/tdlib/TdApi$Chat;"

@Suppress("unused")
val customNamesPatch = patch(
    name = "Custom channel names",
    description = "Adds an option to the menu of channels and groups to give them another name that only you see."
) {
    compatibleWith(COMPATIBILITY_TELEGRAM_X)

    dependsOn(
        settingsPatch,
        tdlibHookPatch
    )

    execute {
        addId("lowmist_custom_name")
        addStrings(
            "lowmist_custom_name" to "Custom name",
            "lowmist_custom_name_message" to "Only you see this name. It is saved on this device.",
            "lowmist_custom_name_remove" to "Remove",
            "lowmist_custom_names_search" to "Search channels and groups",
            "lowmist_custom_names_empty" to "No channels or groups found",
            "lowmist_channel" to "Channel",
            "lowmist_group" to "Group"
        )
        addSetting(
            key = "lowmist_custom_names",
            title = "Custom names",
            summary = "Give channels and groups another name that only you see"
        )
        addTdlibInterceptor(EXTENSION_CLASS)

        // The open chat is a field of the class that creates the menu.
        val chatField = ShowChatMenuFingerprint.originalClassDef.fields.single { it.type == CHAT_CLASS }

        ShowChatMenuFingerprint.let {
            val showMenu = it.instructionMatches.last()
            val (controller, itemIds, titles) = showMenu.instruction.registersUsed

            it.method.addInstructions(
                showMenu.index,
                """
                    iget-object t0, v$controller, $chatField
                    invoke-static { v$itemIds, t0 }, $EXTENSION_CLASS->addMenuItem([I$CHAT_CLASS)[I
                    move-result-object v$itemIds
                    invoke-static { v$titles, t0 }, $EXTENSION_CLASS->addMenuItemTitle([Ljava/lang/String;$CHAT_CLASS)[Ljava/lang/String;
                    move-result-object v$titles
                """
            )
        }

        ChatMenuItemPressedFingerprint.method.addInstructions(
            0,
            """
                iget-object t0, p0, $chatField
                invoke-static { p1, t0 }, $EXTENSION_CLASS->onMenuItemPressed(I$CHAT_CLASS)Z
                move-result t0
                if-eqz t0, :original
                return-void
                :original
                nop
            """
        )
    }
}
