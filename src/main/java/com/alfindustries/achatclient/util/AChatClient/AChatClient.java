package com.alfindustries.achatclient.util.AChatClient;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class AChatClient extends WebSocketClient {
    private static final Logger LOGGER = Logger.getLogger(AChatClient.class.getName());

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
        LOGGER.log(Level.SEVERE, "Socket failure", ex);
    }

    public Logger getLogger() {
        return LOGGER;
    }
}
