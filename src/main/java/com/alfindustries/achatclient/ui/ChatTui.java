package com.alfindustries.achatclient.ui;

import com.alfindustries.achatclient.Main;
import com.alfindustries.achatclient.util.AChatClient.Sessions.User;
import com.alfindustries.achatclient.util.MessageList;
import com.alfindustries.achatclient.util.SimpleClient;
import com.alfindustries.achatclient.util.UserList;
import com.google.gson.JsonObject;
import dev.tamboui.css.engine.StyleEngine;
import dev.tamboui.layout.Padding;
import dev.tamboui.style.Color;
import dev.tamboui.toolkit.Toolkit;
import dev.tamboui.toolkit.app.ToolkitApp;
import dev.tamboui.toolkit.app.ToolkitRunner;
import dev.tamboui.toolkit.element.Element;
import dev.tamboui.toolkit.elements.ListElement;
import dev.tamboui.toolkit.elements.Panel;
import dev.tamboui.toolkit.elements.TextElement;
import dev.tamboui.toolkit.focus.FocusManager;
import dev.tamboui.tui.TuiConfig;
import dev.tamboui.tui.bindings.Actions;
import dev.tamboui.tui.bindings.BindingSets;
import dev.tamboui.tui.bindings.Bindings;
import dev.tamboui.tui.bindings.KeyTrigger;
import dev.tamboui.widgets.common.ScrollBarPolicy;
import dev.tamboui.widgets.input.TextInputState;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.WebSocket;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static dev.tamboui.toolkit.Toolkit.*;

public class ChatTui extends ToolkitApp implements WebSocket.Listener {
    public static User userInfo = new User("temp", new JsonObject());

    private String usernamePrefix = "Guest> ";
    public static MessageList messageList = new MessageList();
    public static UserList userList = new UserList();
    private static SimpleClient socket;

    private final Padding listPadding = new Padding(0, 1, 0, 1);

    private final ListElement<?> messageWidget = list(messageList.getMessageList())
            .id("messageWidget")
            .scrollbar(ScrollBarPolicy.AS_NEEDED)
            .displayOnly()
            .stickyScroll()
            .fill();

    private final ListElement<?> userWidget = list(userList.getUserList())
            .id("userWidget")
            .scrollbar(ScrollBarPolicy.AS_NEEDED)
            .displayOnly()
            .stickyScroll()
            .fill();

    private final Panel userPanel = panel("Users (" + userList.getCount() + " in chat)",
            userWidget)
            .padding(listPadding)
            .fill(1)
            .min(15)
            .focusable(true)
            .rounded()
            .id("userPanel");

    private final Panel chatPanel = panel("Chat",
            messageWidget)
            .padding(listPadding)
            .fill(4)
            .rounded()
            .focusable(true)
            .id("chatPanel");

    private final Panel inputPanel = panel()
            .fill()
            .rounded()
            .id("inputPanel");

    private final TextInputState inputState = new TextInputState(usernamePrefix);

    private final StyleEngine styleEngine = StyleEngine.create();
    private FocusManager focusManager;
    private ToolkitRunner toolkitRunner;

    private final boolean PROD_MODE = true;

    public ChatTui(String username) {
        super();
        userInfo.addProperty("username", username);
    }

    @Override
    protected Element render() {
        updateUserTitle();
        colorFocus();

        if (!inputState.text().startsWith(usernamePrefix)) {
            inputState.setText(usernamePrefix);
            inputState.moveCursorToEnd();
        }

        messageWidget.data(messageList.getMessageList(), this::returnMessageColor);

        userWidget.data(userList.getUserList(), Toolkit::text);

        return panel(
                row(
                        userPanel,
                        chatPanel
                ).fill(3),
                row(
                        inputPanel.add(
                                textInput(inputState)
                                        .id("input")
                                        .onSubmit(() -> submitText(inputState.text()))
                                        .focusable())
                ).fill(1).max(3)
        ).title("aChat").rounded();
    }

    public void setUsername(String username) {
        usernamePrefix = username + "> ";
    }

    private void submitText(String message) {
        message = message.replace(usernamePrefix, "");

        if (!message.isBlank()) {
            if (message.startsWith("/")) {
                doCommand(message.replace("/", ""));
            } else {
                if (PROD_MODE) {
                    socket.sendMessage("message", userInfo, message);
                } else {
                    messageList.addMessage(message);
                }
            }
            inputState.setText(usernamePrefix);
        }
    }

    @Override
    protected TuiConfig configure() {
        Bindings customBindings = BindingSets.standard()
                .toBuilder()
                .unbind(Actions.QUIT)
                .bind(KeyTrigger.ctrl('c'), Actions.QUIT)
                .build();
        return TuiConfig.builder().mouseCapture(true).bindings(customBindings).build();
    }

    private void doCommand(String command) {
        switch (command) {
            case "quit":
                if (PROD_MODE) {
                    socket.close();
                }
                quit();
                break;
            case "clear":
                messageList.clearList();
                break;
            default:
                messageList.addMessage("<WARN> Command not found!");
        }
    }

    @Override
    protected void onStart() {
        setUsername(userInfo.getAsString("username"));

        try {
            styleEngine.loadStylesheet("default", "/chatStyle.tcss");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        styleEngine.setActiveStylesheet("default");
        runner().styleEngine(styleEngine);

        focusManager = runner().focusManager();
        focusManager.setFocus("input");

        if (PROD_MODE) {
            URI addr = null;
            try {
                addr = new URI("ws://" + Main.serverAddr + ":" +Integer.parseInt(Main.serverPort));
            } catch (URISyntaxException e) {
                throw new RuntimeException(e);
            }
            socket = new SimpleClient(addr, messageList, this::quitFunction);

            Thread connectThread = new Thread(() -> {
                boolean ready = false;
                socket.connect();

                while (!ready) {
                    if (socket.isOpen()) {
                        socket.sendMessage("connection", userInfo, "");
                        ready = true;
                        userList.addUser(userInfo.getAsString("username"));
                    }
                }
            });

            connectThread.setDaemon(true);
            connectThread.start();

        } else {
            userList.addUser(userInfo.getAsString("username"));
        }
    }

    @Override
    protected void onStop() {
        System.exit(0);
    }

    private void colorFocus() {
        if (Objects.equals(focusManager.focusedId(), "chatPanel")) {
            chatPanel.borderColor(Color.GREEN);
        } else {
            chatPanel.borderColor(Color.BLUE);
        }
        if (Objects.equals(focusManager.focusedId(), "input")) {
            inputPanel.borderColor(Color.GREEN);
        } else {
            inputPanel.borderColor(Color.BLUE);
        }
        if (Objects.equals(focusManager.focusedId(), "userPanel")) {
            userPanel.borderColor(Color.GREEN);
        } else {
            userPanel.borderColor(Color.BLUE);
        }
    }

    private void updateUserTitle() {
        userPanel.title("Users (" + userList.getCount() + " in chat)");
    }

    private TextElement returnMessageColor(String msg) {
        if (msg != null) {
            if (msg.startsWith("<WARN>")) {
                return Toolkit.text(msg).yellow();
            }
            if (msg.startsWith("<SYS>")) {
                return Toolkit.text(msg).cyan();
            }
            if (msg.startsWith("+")) {
                return Toolkit.text(msg).green();
            }
            if (msg.startsWith("-") || msg.startsWith("<ERROR>")) {
                return Toolkit.text(msg).red();
            }
        }

        return Toolkit.text(msg);
    }

    private void quitFunction() {
        socket.close();
        CompletableFuture.delayedExecutor(3, TimeUnit.SECONDS).execute(() -> {
            this.quit();
            System.exit(0);
        });
    }
}
