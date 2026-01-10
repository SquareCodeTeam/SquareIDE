package ide.square.app.eventbus.api;

public final class SubscribeEventListener extends EventListener {
    private final EventListener handler;
    private final EventPriority priority;
    private final boolean receiveCanceled;

    public SubscribeEventListener(EventListener handler, SubscribeEvent subInfo) {
        this.handler = handler;
        this.priority = subInfo.priority();
        this.receiveCanceled = subInfo.receiveCanceled();
    }

    @Override
    public void invoke(Event event) {
        if (handler != null) {
            if (event instanceof ICancellableEvent) {
                if (receiveCanceled || !event.isCanceled()) {
                    handler.invoke(event);
                }
            } else {
                handler.invoke(event);
            }
        }
    }

    public EventPriority getPriority() {
        return priority;
    }

    public boolean getReceiveCanceled() {
        return receiveCanceled;
    }
}