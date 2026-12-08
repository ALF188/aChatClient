package com.alfindustries.achatclient.util;

import com.alfindustries.achatclient.util.Messages.MessageHandler;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.ConnectException;
import java.net.URI;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * WebSocket client for AChatServer
 */
public class SimpleClient extends WebSocketClient {
    private final MessageList messageList;
    private final UserList userList;
    private static final Logger LOGGER = Logger.getLogger(SimpleClient.class.getName());


    public SimpleClient(URI serverUri, MessageList messageList, UserList userList) {
        super(serverUri);
        this.messageList = messageList;
        this.userList = userList;
    }

    @Override
    public void onOpen(ServerHandshake handshakeData) {
    }

    @Override
    public void onMessage(String message) {
        MessageHandler.receiveMessage(message, messageList, userList);
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        messageList.addMessage("<ERROR> SERVER DISCONNECTED");
    }

    @Override
    public void onError(Exception ex) {
        if (!(ex instanceof ConnectException)) {
            LOGGER.log(Level.SEVERE, "Socket failure", ex);
        } else {
            messageList.addMessage("<ERROR> SERVER DISCONNECTED!");
        }
    }

    /**
     * Preps and sends message to server
     * @param messageType Type of message
     * @param user {@link User} object of outgoing message
     * @param message Object being sent
     */
    public void sendMessage(String messageType, User user, String message) {
        send(MessageHandler.sendMessage(messageType, user, message));
    }
}
