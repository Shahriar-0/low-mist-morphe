package app.lowmist.patches.telegramx.privacy

import app.lowmist.patches.shared.Constants.COMPATIBILITY_TELEGRAM_X
import app.lowmist.patches.shared.Constants.EXTENSION_PACKAGE
import app.lowmist.patches.telegramx.misc.settings.addSetting
import app.lowmist.patches.telegramx.misc.settings.settingsPatch
import app.lowmist.patches.telegramx.misc.tdlib.addTdlibInterceptor
import app.lowmist.patches.telegramx.misc.tdlib.tdlibHookPatch
import app.morphe.patcher.patch.patch

@Suppress("unused")
val ghostModePatch = patch(
    name = "Ghost mode",
    description = "Adds options to hide read receipts, typing and being online."
) {
    compatibleWith(COMPATIBILITY_TELEGRAM_X)

    dependsOn(
        settingsPatch,
        tdlibHookPatch
    )

    execute {
        addSetting(
            key = "lowmist_hide_read_receipts",
            title = "Hide read receipts",
            summary = "Others do not see that you read a message or played a voice message. " +
                    "Chats stay unread until you mark them as read in the chat list."
        )
        addSetting(
            key = "lowmist_hide_typing",
            title = "Hide typing",
            summary = "Others do not see that you are typing, recording or uploading"
        )
        addSetting(
            key = "lowmist_stay_offline",
            title = "Stay offline",
            summary = "Opening Telegram X does not show you as online. Sending a message still does."
        )
        addTdlibInterceptor("$EXTENSION_PACKAGE/privacy/GhostModePatch;")
    }
}
