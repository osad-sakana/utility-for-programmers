package osadsakana.utilitiesforprogrammers.client;

import net.minecraft.client.Minecraft;

/**
 * Window-level helpers.
 *
 * <p>{@link #disablePauseOnLostFocus} keeps the game rendering when focus moves
 * to another window (e.g. a coding environment) instead of pausing.
 *
 * <p>All methods must be called from the main (render) thread.
 */
public final class WindowController {

    public static void disablePauseOnLostFocus(Minecraft mc) {
        if (mc.options != null) {
            mc.options.pauseOnLostFocus = false;
        }
    }

    private WindowController() {
    }
}
