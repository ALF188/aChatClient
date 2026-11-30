package com.alfindustries.achatclient;

import java.net.URI;

public class Constants {

    public static class Logo {
        public final static String logo1 = "            /$$$$$$  /$$                   /$$    ";
        public final static String logo2 =         "           /$$__  $$| $$                  | $$    ";
        public final static String logo3 =         "  /$$$$$$ | $$  \\__/| $$$$$$$   /$$$$$$  /$$$$$$  ";
        public final static String logo4 =         " |____  $$| $$      | $$__  $$ |____  $$|_  $$_/  ";
        public final static String logo5 =         "  /$$$$$$$| $$      | $$  \\ $$  /$$$$$$$  | $$    ";
        public final static String logo6 =         " /$$__  $$| $$    $$| $$  | $$ /$$__  $$  | $$ /$$";
        public final static String logo7 =         "|  $$$$$$$|  $$$$$$/| $$  | $$|  $$$$$$$  |  $$$$/";
        public final static String logo8 =         " \\_______/ \\______/ |__/  |__/ \\_______/   \\___/  ";
    }

    public static class Websocket {
        public final static URI SERVER_ADDR = URI.create("ws://localhost:8080/");
        public final static String USERNAME_ADDR = "http://localhost:8081/check-username?username=";
    }
}
