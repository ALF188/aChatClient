package com.alfindustries.achatclient.util;

import java.util.ArrayList;

public class UserList extends ListElement{

    public UserList() {
        super();
    }

    public ArrayList<String> getUserList() {
        return getArrayList();
    }

    public void addUser(String user) {
        addItem(user);
    }

    public void removeUser(String user) {
        removeItem(user);
    }

    public boolean checkUser(String user) {
        return getUserList().contains(user);
    }
}
