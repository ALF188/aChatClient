package com.alfindustries.achatclient.ui;

import com.alfindustries.achatclient.Main;
import dev.tamboui.css.engine.StyleEngine;
import dev.tamboui.layout.Flex;
import dev.tamboui.style.Color;
import dev.tamboui.toolkit.app.ToolkitApp;
import dev.tamboui.toolkit.element.Element;
import dev.tamboui.widgets.input.TextInputState;
import dev.tamboui.widgets.wavetext.WaveTextState;

import java.io.IOException;

import static dev.tamboui.toolkit.Toolkit.*;
import static com.alfindustries.achatclient.Constants.Logo.*;

public class StartupTui extends ToolkitApp {

    WaveTextState waveState = new WaveTextState();
    TextInputState inputState = new TextInputState();

    private final StyleEngine styleEngine = StyleEngine.create();

    @Override
    protected Element render() {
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
                                                .id("input")
                                )
                                        .fill(1),
                                column().fill(2)
                        ).flex(Flex.SPACE_EVENLY)
                ).fill()
        ).rounded();
    }

    @Override
    protected void onStart() {
        try {
            styleEngine.loadStylesheet("default", "/startupStyle.tcss");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        styleEngine.setActiveStylesheet("default");
        runner().styleEngine(styleEngine);

        runner().focusManager().setFocus("input");

    }

    private void submitText(String text) {
        //TODO validate with server
        if (!text.isBlank()) {
            Main.username = text;
            quit();
        }
    }
}
