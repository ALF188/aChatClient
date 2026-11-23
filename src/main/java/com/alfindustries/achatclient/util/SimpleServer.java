package com.alfindustries.achatclient.util;

import com.alfindustries.achatclient.util.Library.AChatClient;
import com.alfindustries.achatclient.util.Library.Messages.MessageHandler;
import com.alfindustries.achatclient.util.Library.Sessions.User;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;

public class SimpleServer extends AChatClient {
    MessageList messageList;

    public SimpleServer(URI serverUri, MessageList messageList) {
        super(serverUri);
        this.messageList = messageList;
    }

    @Override
    public void onOpen(ServerHandshake handshakeData) {
    }

    @Override
    public void onMessage(String message) {
        MessageHandler.receiveMessage(message, messageList);
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        messageList.addMessage("<ERROR> SERVER DISCONNECTED");
    }

    @Override
    public void onError(Exception ex) {

    }

    public void sendMessage(String messageType, User user, String message) {
        send(MessageHandler.sendMessage(messageType, user, message));
    }
}
