package app.lowmist.extension.telegramx.settings;

import static java.lang.Boolean.TRUE;

import app.morphe.extension.shared.settings.BooleanSetting;

/**
 * The settings of all patches. The texts are declared by the patch that uses the setting.
 * <p>
 * A setting is on by default if it fixes or removes something that nobody wants. It is off by default if it
 * changes how Telegram X looks or works, or what others see.
 * <p>
 * The last parameter is if the app must restart. That is needed if the app only asks for something once.
 */
public final class Settings {
    // Chats
    public static final BooleanSetting HIDE_SPONSORED_MESSAGES = new BooleanSetting("lowmist_hide_sponsored_messages", TRUE);
    public static final BooleanSetting HIDE_PROXY_SPONSOR = new BooleanSetting("lowmist_hide_proxy_sponsor", TRUE, true);

    private Settings() {
    }
}
