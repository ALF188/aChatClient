package com.alfindustries.achatclient.ui;

import com.alfindustries.achatclient.Main;
import com.alfindustries.achatclient.util.HttpHandler;
import dev.tamboui.css.engine.StyleEngine;
import dev.tamboui.layout.Flex;
import dev.tamboui.style.Color;
import dev.tamboui.toolkit.app.ToolkitApp;
import dev.tamboui.toolkit.element.Element;
import dev.tamboui.widgets.input.TextAreaState;
import dev.tamboui.widgets.input.TextInputState;
import dev.tamboui.widgets.wavetext.WaveTextState;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import static com.alfindustries.achatclient.Constants.Username.*;
import static dev.tamboui.toolkit.Toolkit.*;
import static com.alfindustries.achatclient.Constants.Logo.*;

public class StartupTui extends ToolkitApp {

    WaveTextState waveState = new WaveTextState();
    TextInputState inputState = new TextInputState();
    TextAreaState textState = new TextAreaState();

    private final StyleEngine styleEngine = StyleEngine.create();

    /// Render the UI
    @Override
    public Element render() {
        return panel(
                column(
                        row(waveText(logo1, Color.CYAN).state(waveState).oscillate().speed(0.5)),
                        row(waveText(logo2, Color.CYAN).state(waveState).oscillate().speed(0.5)),
                        row(waveText(logo3, Color.CYAN).state(waveState).oscillate().speed(0.5)),
                        row(waveText(logo4, Color.CYAN).state(waveState).oscillate().speed(0.5)),
                        row(waveText(logo5, Color.CYAN).state(waveState).oscillate().speed(0.5)),
                        row(waveText(logo6, Color.CYAN).state(waveState).oscillate().speed(0.5)),
                        row(waveText(logo7, Color.CYAN).state(waveState).oscillate().speed(0.5)),
                        row(waveText(logo8, Color.CYAN).state(waveState).oscillate().speed(0.5)),
                        row(),
                        row(
                                column().fill(2),
                                column(
                                        textInput(inputState)
                                                .title("Username:")
                                                .rounded()
                                                .borderColor(Color.CYAN)
                                                .onSubmit(
                                                        () -> submitText(inputState.text())
                                                )
                                                .fill()
                                                .borderColor(Color.GREEN)
                                                .id("input"),
                                        textArea(textState).red()
                                )
                                        .fill(1),
                                column().fill(2)
                        ).flex(Flex.SPACE_EVENLY)
                ).fill()
        ).rounded();
    }

    @Override
    protected void onStart() {
        // Load CSS of screen
        try {
            styleEngine.loadStylesheet("default", "/startupStyle.tcss");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        styleEngine.setActiveStylesheet("default");
        runner().styleEngine(styleEngine);

        // Set focus to username input
        runner().focusManager().setFocus("input");
    }

    /**
     * Fires when user submits username input <br>
     * Checks with server to see if the username is available
     *
     * @param text Username in input
     */
    private void submitText(String text) {
        URI addr;
        try {
            addr = new URI("http://" + Main.serverAddr + ":" + Main.usernamePort + "/check-username?username=");
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        if (!text.isBlank()) {
            if (validateUsername(text)) {
                String response = HttpHandler.getRequest(addr + text);
                switch (response) {
                    case "AVAILABLE" -> {
                        Main.username = text;
                        quit();
                    }
                    case "TAKEN" -> {
                        inputState.clear();
                        textState.setText("Username unavailable!");
                    }
                    case "SOCKOPT" -> textState.setText("Server is unavailable");
                    case "ERROR" -> textState.setText("ERROR");
                }
            } else {
                inputState.clear();
                textState.setText("Username unavailable!");
            }
        }
    }

    /// Gets the current username input
    public String getUsername() {
        return inputState.text();
    }

    /// Gets the current error message below the username input
    public String getError() {
        return textState.text();
    }

    /// Checks if username matches regex pattern of any alphanumeric values with 1-15 characters
    private boolean validateUsername(String username) {
        return USERNAME_PATTERN.matcher(username).matches();
    }

}

