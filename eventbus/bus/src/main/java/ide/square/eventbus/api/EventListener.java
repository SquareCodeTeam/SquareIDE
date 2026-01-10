package ide.square.app.eventbus.api;

public abstract sealed class EventListener permits ReflectionEventListener, SubscribeEventListener {
    public abstract void invoke(Event event);

    public abstract EventPriority getPriority();
}