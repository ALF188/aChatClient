package com.alfindustries.achatclient.util.Library.Messages;

import com.alfindustries.achatclient.ui.ChatTui;
import com.alfindustries.achatclient.util.Library.Sessions.User;
import com.alfindustries.achatclient.util.MessageList;
import com.alfindustries.achatclient.util.UserList;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

public class MessageHandler {
    private static final Gson gson = new Gson();

    public static String sendMessage(String messageType, User user, String message) {
        Message output = new Message(messageType, user, message);

        return gson.toJson(output);
    }

    public static void receiveMessage(String message, MessageList messageList) {
        Message input = gson.fromJson(message, Message.class);
        String username = input.user().getAsString("username");

        if (input.messageType().equals("welcome")) {
            ChatTui.userInfo = ChatTui.userInfo.updateId(input.user().id());
        }

        if (input.messageType().equals("message")) {
            String data = input.message();

            String output = username + "> " + data;

            messageList.addMessage(output);
        }

        if (input.messageType().equals("connection")) {
            if (!ChatTui.userList.checkUser(username)) {
                ChatTui.userList.addUser(username);
            }

            messageList.addMessage("+" + username);

            Type listType = new TypeToken<ArrayList<String>>() {
            }.getType();

            JsonElement userObj = input.user().properties().getAsJsonObject("userList").get("arrayList");

            ArrayList<String> userList = gson.fromJson(userObj, listType);

            for (String user : userList) {
                if (!ChatTui.userList.checkUser(user)) {
                    ChatTui.userList.addUser(user);
                }
            }
        }

        if (input.messageType().equals("disconnection")) {
            ChatTui.userList.removeUser(username);
            messageList.addMessage("-" + username);
        }

        if (input.messageType().equals("messageList")) {
            Type dequeType = new TypeToken<ArrayDeque<String>>() {}.getType();
            Deque<String> messages = gson.fromJson(input.message(), dequeType);

            messageList.addAll(messages);
        }
    }
}
