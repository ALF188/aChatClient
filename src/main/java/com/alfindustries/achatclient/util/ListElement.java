package com.alfindustries.achatclient.util;

import java.util.ArrayList;

/**
 * Base class for all ArrayList Classes
 * @see MessageList
 * @see UserList
 */
public abstract class ListElement {
    private final ArrayList<String> arrayList;

    public ListElement() {
        this.arrayList = new ArrayList<>();
    }

    protected ArrayList<String> getArrayList() {
        return arrayList;
    }

    protected void addItem(String item) {
        arrayList.add(item);
    }

    protected void removeItem(String item) {
        arrayList.remove(item);
    }

    public void clearList() {
        arrayList.clear();
    }

    public int getCount() {
        return arrayList.size();
    }
}
