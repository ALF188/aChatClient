package com.alfindustries.achatclient;

import com.alfindustries.achatclient.ui.ChatTui;
import com.alfindustries.achatclient.ui.StartupTui;

public class Main {
    public static String username = "temp";

    public static void main(String[] args) throws Exception {

        StartupTui startupTui = new StartupTui();
        startupTui.run();

        ChatTui chatTui = new ChatTui(username);

        chatTui.run();
    }
}
