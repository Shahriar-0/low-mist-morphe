package org.drinkless.tdlib;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Used instead of the real class, which needs the native library. Each request is answered with {@link TdApi.Ok}.
 */
public class Client {

    public static final class Event {
        final int clientId;
        final long id;
        final TdApi.Object object;

        public Event(int clientId, long id, TdApi.Object object) {
            this.clientId = clientId;
            this.id = id;
            this.object = object;
        }
    }

    /**
     * What TDLib was sent.
     */
    public static final List<TdApi.Function<?>> sent = new ArrayList<>();
    /**
     * What TDLib returns next.
     */
    public static final Queue<Event> events = new ArrayDeque<>();

    public static synchronized int nativeClientReceive(
            int[] clientIds, long[] eventIds, TdApi.Object[] objects, double timeout) {
        int count = 0;
        while (count < objects.length && !events.isEmpty()) {
            Event event = events.remove();
            clientIds[count] = event.clientId;
            eventIds[count] = event.id;
            objects[count++] = event.object;
        }
        return count;
    }

    public static synchronized void nativeClientSend(int clientId, long eventId, TdApi.Function<?> function) {
        sent.add(function);
        events.add(new Event(clientId, eventId, new TdApi.Ok()));
    }
}
