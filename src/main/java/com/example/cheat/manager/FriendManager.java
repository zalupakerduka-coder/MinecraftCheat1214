package com.example.cheat.manager;

import java.util.ArrayList;
import java.util.List;

public class FriendManager {
    private final List<String> friends = new ArrayList<>();

    public void addFriend(String name) {
        if (!friends.contains(name)) {
            friends.add(name);
        }
    }

    public void removeFriend(String name) {
        friends.remove(name);
    }

    public boolean isFriend(String name) {
        return friends.contains(name);
    }

    public List<String> getFriends() {
        return new ArrayList<>(friends);
    }
}
