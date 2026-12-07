import com.alfindustries.achatclient.ui.ChatTui;
import dev.tamboui.toolkit.app.ToolkitTestRunner;
import dev.tamboui.tui.event.KeyModifiers;
import dev.tamboui.tui.pilot.Pilot;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ChatTest {
    private ChatTui app;

    /**
     * Initializes a new chat UI before every test
     */
    @BeforeEach
    void setup() {
        app = new ChatTui("GUEST");
    }

    /**
     * Verifies the app exits cleanly on control + c
     */
    @Test
    void exitClean() {
        try (ToolkitTestRunner test = ToolkitTestRunner.runTest(app::render)) {
            Pilot pilot = test.pilot();

            pilot.press('c', KeyModifiers.CTRL);
            pilot.pause();

            assertFalse(test.runner().isRunning());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
}
