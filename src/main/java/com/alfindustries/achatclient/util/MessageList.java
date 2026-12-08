package com.alfindustries.achatclient.util;

import java.util.*;

/// List of chat messages
public class MessageList implements Listable{
    private final Deque<String> messageList;

    public MessageList() {
        this.messageList = new ArrayDeque<>();
    }

    /// Get message list as a {@link Deque}
    public Deque<String> getMessageDeque() {
        return new ArrayDeque<>(messageList);
    }

    /// Get message list as a {@link List}
    public List<String> getMessageList() {
        return List.copyOf(messageList);
    }

    /// Add a message to the list
    public void addMessage(String item) {
        messageList.add(item);
    }

    /// Remove a message from the list
    public void removeMessage(String item) {
        messageList.remove(item);
    }

    /// Remove all messages from the list
    public void clearList() {
        messageList.clear();
    }

    /// Get the size of the message list
    public int getCount() {
        return messageList.size();
    }

    /// Add all messages from a {@link Collection}
    public void addAll(Collection<String> messages) {
        messageList.addAll(messages);
    }

}
