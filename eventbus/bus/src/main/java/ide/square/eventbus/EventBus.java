package ide.square.app.eventbus;

import ide.square.app.eventbus.api.Event;
import ide.square.app.eventbus.api.EventListener;
import ide.square.app.eventbus.api.IEventBus;
import ide.square.app.eventbus.api.ReflectionEventListener;
import ide.square.app.eventbus.api.SubscribeEvent;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class EventBus implements IEventBus {
    private final ConcurrentHashMap<Object, List<EventListener>> listenersMap =
            new ConcurrentHashMap<>();

    @Override
    public void register(final Object target) {
        if (listenersMap.containsKey(target)) return;

        for (Method method : target.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(SubscribeEvent.class)) {
                SubscribeEvent annotation = method.getAnnotation(SubscribeEvent.class);
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 1
                        || !Event.class.isAssignableFrom(parameterTypes[0])) {
                    throw new IllegalArgumentException(
                            "SubscribeEvent method must have exactly one parameter of type Event");
                }
                Class<? extends Event> eventType = (Class<? extends Event>) parameterTypes[0];
                EventListener listener = createReflectionEventListener(target, method, annotation);
                registerListener(eventType, listener, annotation);
            }
        }
    }

    private EventListener createReflectionEventListener(
            final Object target, Method method, SubscribeEvent annotation) {
        return new ReflectionEventListener(target, method, annotation.priority());
    }

    private void registerListener(
            Class<? extends Event> eventType, EventListener listener, Object owner) {
        listenersMap.computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>()).add(listener);

        sortListenersByPriority(eventType);
    }

    private void sortListenersByPriority(Class<? extends Event> eventType) {
        List<EventListener> listeners = listenersMap.get(eventType);
        if (listeners != null) {
            listeners.sort(Comparator.comparing(EventListener::getPriority));
        }
    }

    @Override
    public <T extends Event> T post(T event) {
        List<EventListener> listenersCopy = new ArrayList<>(listenersMap.get(event.getClass()));
        return post(event, listenersCopy.toArray(new EventListener[0]));
    }

    private <T extends Event> T post(T event, EventListener[] listeners) {
        int index = 0;
        try {
            for (; index < listeners.length; index++) {
                listeners[index].invoke(event);
            }
        } catch (Throwable throwable) {
            throw throwable;
        }
        return event;
    }
}