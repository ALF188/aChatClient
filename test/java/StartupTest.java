package java;

import com.alfindustries.achatclient.ui.StartupTui;
import dev.tamboui.toolkit.app.ToolkitTestRunner;
import dev.tamboui.tui.event.KeyCode;
import dev.tamboui.tui.pilot.Pilot;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class StartupTest {
    private StartupTui app;

    @BeforeEach
    void setup() {
        app = new StartupTui();
    }

    @Test
    void testNormalUsername() {
        try (ToolkitTestRunner test = ToolkitTestRunner.runTest(app::render)) {
            Pilot pilot = test.pilot();

            pilot.press("a");
            pilot.pause();
            pilot.press("l");
            pilot.pause();
            pilot.press("f");
            pilot.pause();
            pilot.press(KeyCode.ENTER);

            assertEquals("alf", app.getUsername());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    @Test
    void testBadUsername() {
        try (ToolkitTestRunner test = ToolkitTestRunner.runTest(app::render)) {
            Pilot pilot = test.pilot();

            pilot.press("%");
            pilot.pause();
            pilot.press("l");
            pilot.pause();
            pilot.press("-");
            pilot.pause();
            pilot.press(KeyCode.ENTER);

            assertEquals("Username unavailable!", app.getError());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
}