package com.alfindustries.achatclient;

import com.alfindustries.achatclient.ui.ChatTui;
import com.alfindustries.achatclient.ui.StartupTui;
import com.alfindustries.achatclient.util.Library.Sessions.User;

public class Main {
    public static String username;

    public static void main(String[] args) throws Exception {

        StartupTui startupTui = new StartupTui();
        startupTui.run();

        ChatTui chatTui = new ChatTui(username);

        chatTui.run();
    }
}
