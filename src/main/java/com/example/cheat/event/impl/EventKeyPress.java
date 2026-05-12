package com.example.cheat.event.impl;

import com.example.cheat.event.Event;

public class EventKeyPress extends Event {
    private int keyCode;

    public EventKeyPress(int keyCode) {
        this.keyCode = keyCode;
    }

    public int getKeyCode() {
        return keyCode;
    }
}
