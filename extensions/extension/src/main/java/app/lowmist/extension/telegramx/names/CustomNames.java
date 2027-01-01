package app.lowmist.extension.telegramx.names;

import androidx.annotation.Nullable;

import org.drinkless.tdlib.TdApi;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import app.lowmist.extension.telegramx.settings.Settings;
import app.lowmist.extension.telegramx.tdlib.ChatStore;
import app.lowmist.extension.telegramx.tdlib.ChatStore.ChatInfo;
import app.lowmist.extension.telegramx.tdlib.TdlibHook;
import app.morphe.extension.shared.Logger;

/**
 * The names that the user gave to channels and groups. They are only saved on this device.
 */
public final class CustomNames {

    private static final Map<Long, String> names = load(Settings.CUSTOM_NAMES.get());

    private CustomNames() {
    }

    static Map<Long, String> load(String json) {
        Map<Long, String> loaded = new ConcurrentHashMap<>();
        if (json.isEmpty()) return loaded;

        try {
            JSONObject object = new JSONObject(json);
            for (Iterator<String> keys = object.keys(); keys.hasNext(); ) {
                String chatId = keys.next();
                loaded.put(Long.parseLong(chatId), object.getString(chatId));
            }
        } catch (JSONException | NumberFormatException ex) {
            Logger.printException(() -> "Could not load custom names", ex);
        }
        return loaded;
    }

    @Nullable
    public static String get(long chatId) {
        return names.get(chatId);
    }

    static Map<Long, String> getAll() {
        return names;
    }

    /**
     * @param name The new name, or an empty string to use the original name again.
     */
    public static synchronized void set(long chatId, String name) {
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            names.remove(chatId);
        } else {
            names.put(chatId, trimmed);
        }

        try {
            JSONObject object = new JSONObject();
            for (Map.Entry<Long, String> entry : names.entrySet()) {
                object.put(String.valueOf(entry.getKey()), entry.getValue());
            }
            Settings.CUSTOM_NAMES.save(object.toString());
        } catch (JSONException ex) {
            Logger.printException(() -> "Could not save custom names", ex);
        }

        // The same as if the name was changed in Telegram, so everything that shows it is updated.
        for (int clientId : ChatStore.getClientsWithChat(chatId)) {
            ChatInfo chat = ChatStore.get(clientId, chatId);
            if (chat != null) {
                String title = trimmed.isEmpty() ? chat.title : trimmed;
                TdlibHook.injectUpdate(clientId, new TdApi.UpdateChatTitle(chatId, title));
            }
        }
    }
}
