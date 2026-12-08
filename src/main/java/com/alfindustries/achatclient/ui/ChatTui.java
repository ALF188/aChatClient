package com.alfindustries.achatclient.ui;

import com.alfindustries.achatclient.Main;
import com.alfindustries.achatclient.util.MessageList;
import com.alfindustries.achatclient.util.SimpleClient;
import com.alfindustries.achatclient.util.User;
import com.alfindustries.achatclient.util.UserList;
import com.google.gson.JsonObject;
import dev.tamboui.css.engine.StyleEngine;
import dev.tamboui.layout.Padding;
import dev.tamboui.style.Color;
import dev.tamboui.toolkit.Toolkit;
import dev.tamboui.toolkit.app.ToolkitApp;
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
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.WebSocket;
import java.util.Objects;

import static dev.tamboui.toolkit.Toolkit.*;

/**
 * TamboUI chat interface and {@link SimpleClient} initialization
 */
public class ChatTui extends ToolkitApp implements WebSocket.Listener {
    /// User object to send with outgoing messages
    public static User userInfo = new User("temp", new JsonObject());

    // For UI input panel
    private String usernamePrefix = "Guest> ";

    /// Array for incoming messages from server
    private static final MessageList messageList = new MessageList();
    /// Array of connected users
    private static final UserList userList = new UserList();
    /// WebSocket client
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

    /**
     * Initialize the chat interface <br>
     * Use .run() to start
     *
     * @param username User nickname
     */
    public ChatTui(String username) {
        super();
        userInfo.addProperty("username", username);
    }

    // Looped to update screen
    @Override
    public Element render() {
        // Update amount of connected users
        updateUserTitle();
        // Change color of focused object
        colorFocus();

        // Don't allow user to delete the prefix on the input
        if (!inputState.text().startsWith(usernamePrefix)) {
            inputState.setText(usernamePrefix);
            inputState.moveCursorToEnd();
        }

        // Update message list visually
        // Add color to message if system message
        messageWidget.data(messageList.getMessageList(), this::returnMessageColor);

        // Update user list visually
        userWidget.data(userList.getUserList(), Toolkit::text);

        // Render screen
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

    /// Sets the user's nickname
    public void setUsername(String username) {
        usernamePrefix = username + "> ";
    }

    /// Fires when user hits enter
    private void submitText(String message) {
        message = message.replace(usernamePrefix, "");

        // Checks if input is a command
        if (!message.isBlank()) {
            if (message.startsWith("/")) {
                doCommand(message.replace("/", ""));
            } else {
                socket.sendMessage("message", userInfo, message);
            }
            inputState.setText(usernamePrefix);
        }
    }

    @Override
    protected TuiConfig configure() {
        // Ensure ctrl+c still fires
        Bindings customBindings = BindingSets.standard()
                .toBuilder()
                .unbind(Actions.QUIT)
                .bind(KeyTrigger.ctrl('c'), Actions.QUIT)
                .build();
        return TuiConfig.builder().mouseCapture(true).bindings(customBindings).build();
    }

    /**
     * Parses command
     * @param command User input without leading slash
     */
    private void doCommand(String command) {
        switch (command) {
            case "quit":
                socket.close();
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

        // Use css to style screen
        try {
            styleEngine.loadStylesheet("default", "/chatStyle.tcss");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        styleEngine.setActiveStylesheet("default");
        runner().styleEngine(styleEngine);

        // Set focus on input
        focusManager = runner().focusManager();
        focusManager.setFocus("input");

        // Attempt to connect to server
        URI addr;
        try {
            addr = new URI("ws://" + Main.serverAddr + ":" + Integer.parseInt(Main.serverPort));
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        socket = new SimpleClient(addr, messageList, userList);

        // Allows UI to load while waiting to connect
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
    }

    @Override
    protected void onStop() {
        System.exit(0);
    }

    /// Change color of focused element to green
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

    /// Update visual count of user list
    private void updateUserTitle() {
        userPanel.title("Users (" + userList.getCount() + " in chat)");
    }

    /// Returns text obj with color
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
}
