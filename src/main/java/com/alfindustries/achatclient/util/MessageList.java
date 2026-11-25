package com.alfindustries.achatclient.util;

import java.util.ArrayList;
import java.util.Collection;

public class MessageList extends ListElement {

    public MessageList() {
        super();
    }

    public ArrayList<String> getMessageList() {
        return getArrayList();
    }

    public void addMessage(String message) {
        addItem(message);
    }

    public void removeMessage(String message) {
        removeItem(message);
    }

    public void addAll(Collection<String> messages) {
        getMessageList().addAll(messages);
    }

}
