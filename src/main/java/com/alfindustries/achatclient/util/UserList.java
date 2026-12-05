package com.alfindustries.achatclient.util;

import java.util.ArrayList;

/// List of connected users
public class UserList extends ListElement{

    public UserList() {
        super();
    }

    public ArrayList<String> getUserList() {
        return getArrayList();
    }

    /// Add user to list
    public void addUser(String user) {
        addItem(user);
    }

    /// Remove user from list
    public void removeUser(String user) {
        removeItem(user);
    }

    /// Check if user is on not the list
    public boolean userMissing(String user) {
        return !getUserList().contains(user);
    }
}
