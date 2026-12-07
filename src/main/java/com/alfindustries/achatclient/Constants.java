package com.alfindustries.achatclient;

import java.util.regex.Pattern;

public class Constants {

    /// Welcome logo split into lines
    public static class Logo {
        public final static String logo1 = "            /$$$$$$  /$$                   /$$    ";
        public final static String logo2 = "           /$$__  $$| $$                  | $$    ";
        public final static String logo3 = "  /$$$$$$ | $$  \\__/| $$$$$$$   /$$$$$$  /$$$$$$  ";
        public final static String logo4 = " |____  $$| $$      | $$__  $$ |____  $$|_  $$_/  ";
        public final static String logo5 = "  /$$$$$$$| $$      | $$  \\ $$  /$$$$$$$  | $$    ";
        public final static String logo6 = " /$$__  $$| $$    $$| $$  | $$ /$$__  $$  | $$ /$$";
        public final static String logo7 = "|  $$$$$$$|  $$$$$$/| $$  | $$|  $$$$$$$  |  $$$$/";
        public final static String logo8 = " \\_______/ \\______/ |__/  |__/ \\_______/   \\___/  ";
    }

    public static class Username {
        /// Any alphanumeric value between 1-15 characters in length
        public static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9]{1,15}$");
    }
}
