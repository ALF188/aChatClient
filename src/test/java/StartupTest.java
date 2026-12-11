import com.alfindustries.achatclient.ui.StartupTui;
import dev.tamboui.toolkit.app.ToolkitTestRunner;
import dev.tamboui.tui.event.KeyCode;
import dev.tamboui.tui.event.KeyModifiers;
import dev.tamboui.tui.pilot.Pilot;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Username UI Testing")
public class StartupTest {
    private StartupTui app;

    /**
     * Initializes a fresh startup UI before each test
     */
    @BeforeEach
    void setup() {
        app = new StartupTui();
    }

    /**
     *  Verifies that {@link StartupTui} focuses the input when the app starts, and that it accepts input
     */
    @Timeout(10)
    @DisplayName("Test Normal Username")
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
            pilot.pause();

            Thread.sleep(1000);
            System.out.println(app.getError());
            assertEquals("Server is unavailable", app.getError());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    /**
     * Verifies that the input rejects bad usernames
     */
    @DisplayName("Test Bad Username")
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

    /**
     * Verifies the tui exits cleanly if exited before inputting a username
     */
    @Test
    @DisplayName("Test Ctrl + C")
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