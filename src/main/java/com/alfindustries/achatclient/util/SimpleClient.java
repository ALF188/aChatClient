package com.alfindustries.achatclient.util;

import com.alfindustries.achatclient.util.Library.AChatClient;
import com.alfindustries.achatclient.util.Library.Messages.MessageHandler;
import com.alfindustries.achatclient.util.Library.Sessions.User;
import org.java_websocket.handshake.ServerHandshake;

import java.net.ConnectException;
import java.net.URI;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class SimpleClient extends AChatClient {
    MessageList messageList;
    private final Runnable quitFunction;

    public SimpleClient(URI serverUri, MessageList messageList, Runnable quitFunction) {
        super(serverUri);
        this.messageList = messageList;
        this.quitFunction = quitFunction;
    }

    @Override
    public void onOpen(ServerHandshake handshakeData) {
    }

    @Override
    public void onMessage(String message) {
        MessageHandler.receiveMessage(message, messageList);
        // messageList.addMessage(message);
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        messageList.addMessage("<ERROR> SERVER DISCONNECTED");
    }

    @Override
    public void onError(Exception ex) {
        if (!(ex instanceof ConnectException)) {
            ex.printStackTrace();
        } else {
            messageList.addMessage("<ERROR> SERVER DISCONNECTED!");
            messageList.addMessage("<ERROR> Quitting in 3 seconds!");
            quitFunction.run();
        }
    }

    public void sendMessage(String messageType, User user, String message) {
        send(MessageHandler.sendMessage(messageType, user, message));
    }
}
