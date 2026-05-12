package com.example.cheat.event.impl;

import com.example.cheat.event.Event;

public class EventRender3D extends Event {
    private float partialTicks;

    public EventRender3D(float partialTicks) {
        this.partialTicks = partialTicks;
    }

    public float getPartialTicks() {
        return partialTicks;
    }
}
