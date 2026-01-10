package ide.square.app.eventbus.api;

public interface IEventBus {
    void register(Object target);

    <T extends Event> T post(T event);
}