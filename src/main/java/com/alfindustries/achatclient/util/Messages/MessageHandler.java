package com.alfindustries.achatclient.util.Messages;

import com.alfindustries.achatclient.ui.ChatTui;
import com.alfindustries.achatclient.util.User;
import com.alfindustries.achatclient.util.MessageList;
import com.alfindustries.achatclient.util.UserList;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;


/// Static class to handle preparing messages for sending
public class MessageHandler {
    private static final Gson gson = new Gson();

    /**
     * Prepares message to send
     * @param messageType Type of message
     * @param message Data for message
     * @return JSON object of outgoing message in a String
     */
    public static String sendMessage(String messageType, User user, String message) {
        Message output = new Message(messageType, user, message);

        return gson.toJson(output);
    }

    /**
     * Receives message from server
     * @param message {@link Message} object serialized from server
     * @param messageList {@link MessageList} from {@link ChatTui}
     */
    public static void receiveMessage(String message, MessageList messageList, UserList userList) {
        Message input = gson.fromJson(message, Message.class);
        String username = input.user().getAsString("username");

        // Get user id from server
        if (input.messageType().equals("welcome")) {
            ChatTui.userInfo = ChatTui.userInfo.updateId(input.user().id());
        }

        // Normal text message
        if (input.messageType().equals("message")) {
            String data = input.message();

            String output = username + "> " + data;

            messageList.addMessage(output);
        }

        // New user incoming
        // Goes through user list and updates all
        if (input.messageType().equals("connection")) {
            // Only add user if not already on list
            if (userList.userMissing(username)) {
                userList.addUser(username);
            }

            messageList.addMessage("+" + username);

            Type listType = new TypeToken<ArrayList<String>>() {
            }.getType();

            JsonElement userObj = input.user().properties().getAsJsonObject("userList").get("arrayList");

            ArrayList<String> userJson = gson.fromJson(userObj, listType);

            for (String user : userJson) {
                if (userList.userMissing(user)) {
                    userList.addUser(user);
                }
            }
        }

        // Removes user after disconnection
        if (input.messageType().equals("disconnection")) {
            userList.removeUser(username);
            messageList.addMessage("-" + username);
        }

        // Receives old messages when connecting
        if (input.messageType().equals("messageList")) {
            Type dequeType = new TypeToken<ArrayDeque<String>>() {
            }.getType();
            Deque<String> messages = gson.fromJson(input.message(), dequeType);

            messageList.addAll(messages);
        }
    }
}
