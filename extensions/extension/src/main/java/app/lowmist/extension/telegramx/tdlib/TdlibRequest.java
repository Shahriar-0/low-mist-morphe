package app.lowmist.extension.telegramx.tdlib;

import androidx.annotation.Nullable;

import org.drinkless.tdlib.TdApi;

/**
 * A request that the app is about to send.
 */
public final class TdlibRequest {
    /**
     * TDLib has one client for each account.
     */
    public final int clientId;
    public final TdApi.Function<?> function;

    @Nullable
    private TdApi.Object answer;

    public TdlibRequest(int clientId, TdApi.Function<?> function) {
        this.clientId = clientId;
        this.function = function;
    }

    /**
     * Gives this to the app as the result of the request. Nothing is sent to Telegram.
     */
    public void answer(TdApi.Object result) {
        answer = result;
    }

    @Nullable
    public TdApi.Object getAnswer() {
        return answer;
    }
}
