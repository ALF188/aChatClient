package com.alfindustries.achatclient.util.Messages;

import com.alfindustries.achatclient.util.User;

/**
 * Message object to hold JSON information to send to server
 * @param messageType Type of message
 * @param user {@link User} object to hold user information
 * @param message Data in message
 */
public record Message(String messageType, User user, String message) {
}
