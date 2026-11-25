package com.alfindustries.achatclient.util.Library;

import com.alfindustries.achatclient.util.Library.Messages.MessageHandler;
import com.alfindustries.achatclient.util.Library.Sessions.User;
import com.alfindustries.achatclient.util.MessageList;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;

public abstract class AChatClient extends WebSocketClient {

    public AChatClient(URI serverUri) {
        super(serverUri);
    }

    @Override
    public void onOpen(ServerHandshake handshakeData) {

    }

    @Override
    public void onMessage(String message) {
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
    }

    @Override
    public void onError(Exception ex) {
        ex.printStackTrace();
    }

    public void sendMessage(String messageType, User user, String message) {

    }
}
