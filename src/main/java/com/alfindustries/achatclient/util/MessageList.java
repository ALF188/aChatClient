package com.alfindustries.achatclient.util;

import java.util.ArrayList;
import java.util.Collection;

/// List of chat messages
public class MessageList extends ListElement {

    public MessageList() {
        super();
    }

    public ArrayList<String> getMessageList() {
        return getArrayList();
    }

    /// Add a message to the list
    public void addMessage(String message) {
        addItem(message);
    }

    /// Add all messages from a collection
    public void addAll(Collection<String> messages) {
        getMessageList().addAll(messages);
    }

}
