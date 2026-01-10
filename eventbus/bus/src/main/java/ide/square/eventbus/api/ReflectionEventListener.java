package ide.square.app.eventbus.api;

import java.lang.reflect.Method;

public final class ReflectionEventListener extends EventListener {
    private final Object target;
    private final Method method;
    private final EventPriority priority;

    public ReflectionEventListener(Object target, Method method, EventPriority priority) {
        this.target = target;
        this.method = method;
        this.priority = priority;
    }

    @Override
    public void invoke(Event event) {
        try {
            method.setAccessible(true);
            method.invoke(target, event);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Error invoking event handler for method: " + method.getName(), e);
        }
    }

    @Override
    public EventPriority getPriority() {
        return priority;
    }
}