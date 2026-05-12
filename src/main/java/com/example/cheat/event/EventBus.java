package com.example.cheat.event;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventBus {
    private final Map<Class<? extends Event>, List<Listener>> listeners = new HashMap<>();

    public void register(Object listener) {
        for (Method method : listener.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(EventHandler.class) && method.getParameterCount() == 1) {
                Class<?> eventType = method.getParameterTypes()[0];
                if (Event.class.isAssignableFrom(eventType)) {
                    @SuppressWarnings("unchecked")
                    Class<? extends Event> eventClass = (Class<? extends Event>) eventType;
                    listeners.computeIfAbsent(eventClass, k -> new ArrayList<>()).add(new Listener(listener, method));
                    method.setAccessible(true);
                }
            }
        }
    }

    public void unregister(Object listener) {
        listeners.values().forEach(list -> list.removeIf(l -> l.getTarget() == listener));
    }

    public void post(Event event) {
        List<Listener> eventListeners = listeners.get(event.getClass());
        if (eventListeners != null) {
            for (Listener listener : new ArrayList<>(eventListeners)) {
                try {
                    listener.getMethod().invoke(listener.getTarget(), event);
                    if (event.isCancelled()) {
                        break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static class Listener {
        private final Object target;
        private final Method method;

        public Listener(Object target, Method method) {
            this.target = target;
            this.method = method;
        }

        public Object getTarget() {
            return target;
        }

        public Method getMethod() {
            return method;
        }
    }
}
