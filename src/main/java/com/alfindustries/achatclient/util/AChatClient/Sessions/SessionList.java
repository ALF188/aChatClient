package com.alfindustries.achatclient.util.AChatClient.Sessions;

import org.java_websocket.WebSocket;

import java.util.HashMap;

public class SessionList {
    HashMap<String, User> sessions = new HashMap<>();

    public int size() {
        return sessions.size();
    }

    public boolean isEmpty() {
        return sessions.isEmpty();
    }

    public void put(WebSocket session) {
        sessions.put(session.<User>getAttachment().id(), session.getAttachment());
    }

    public boolean contains(String id) {
        return sessions.containsKey(id);
    }

    public void remove(String id) {
        sessions.remove(id);
    }

    public void remove(WebSocket session) {
        sessions.remove((String) session.getAttachment());
    }

    public void clear() {
        sessions.clear();
    }
}
