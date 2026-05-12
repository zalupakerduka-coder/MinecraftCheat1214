package com.example.cheat.event.impl;

import com.example.cheat.event.Event;

public class EventRender2D extends Event {
    private float partialTicks;

    public EventRender2D(float partialTicks) {
        this.partialTicks = partialTicks;
    }

    public float getPartialTicks() {
        return partialTicks;
    }
}
