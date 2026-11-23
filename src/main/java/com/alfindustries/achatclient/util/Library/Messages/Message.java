package com.alfindustries.achatclient.util.Library.Messages;

import com.alfindustries.achatclient.util.Library.Sessions.User;

public record Message(String messageType, User user, String message) {
}
