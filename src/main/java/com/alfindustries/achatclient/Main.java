package com.alfindustries.achatclient;

import com.alfindustries.achatclient.ui.ChatTui;
import com.alfindustries.achatclient.ui.StartupTui;

import java.util.Objects;

public class Main {
    public static String username = ".temp";

    /// Server ip
    public static String serverAddr = System.getProperty("server.host", "localhost");
    /// Chat port
    public static String serverPort = System.getProperty("server.port", "8080");
    /// Username query port
    public static String usernamePort = System.getProperty("server.usernamePort", "8081");

    public static void main(String[] args) throws Exception {
        // Welcome screen and username check
        StartupTui startupTui = new StartupTui();
        startupTui.run();

        // Check that the username was actually set
        if (!Objects.equals(username, ".temp")) {
            // Chat UI
            ChatTui chatTui = new ChatTui(username);
            chatTui.run();
        } else {
            System.exit(0);
        }
    }
}
