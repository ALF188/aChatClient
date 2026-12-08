
package com.alfindustries.achatclient.util;

import java.util.ArrayList;

/// List of connected users
public class UserList implements Listable {

    private final ArrayList<String> arrayList;

    public UserList() {
        this.arrayList = new ArrayList<>();
    }

    public ArrayList<String> getUserList() {
        return new ArrayList<>(arrayList);
    }

    /// Add user to list
    public void addUser(String user) {
        arrayList.add(user);
    }

    /// Remove user from list
    public void removeUser(String user) {
        arrayList.remove(user);
    }

    /// Check if user is not on the list
    public boolean userMissing(String user) {
        return !arrayList.contains(user);
    }

    /// Clear the list
    public void clearList() {
        arrayList.clear();
    }

    /// Get number of users
    public int getCount() {
        return arrayList.size();
    }
}
