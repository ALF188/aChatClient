package com.alfindustries.achatclient.util.AChatClient.Messages;

import com.alfindustries.achatclient.util.AChatClient.Sessions.User;

public record Message(String messageType, User user, String message) {
}
