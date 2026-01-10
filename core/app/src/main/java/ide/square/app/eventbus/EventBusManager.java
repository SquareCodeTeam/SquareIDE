package ide.square.app.eventbus;

import ide.square.app.eventbus.api.IEventBus;

import java.util.HashMap;
import java.util.Map;

public class EventBusManager {
    private static final Map<EventBusType, IEventBus> busMap = new HashMap<>();
    
    private static final EventBusType defaultBusType = EventBusType.MAIN;

    static {
        busMap.put(EventBusType.MAIN, new EventBus());
        busMap.put(EventBusType.IDE, new EventBus());
        busMap.put(EventBusType.LSP, new EventBus());
    }

    public static IEventBus getBus(EventBusType busType) {
        return busMap.get(busType);
    }

    public static IEventBus getDefaultBus() {
        return busMap.get(defaultBusType);
    }
}