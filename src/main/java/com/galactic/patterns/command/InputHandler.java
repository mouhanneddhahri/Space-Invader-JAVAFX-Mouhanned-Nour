package com.galactic.patterns.command;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import java.util.HashMap;

import java.util.Map;
public class InputHandler {
    private Map<KeyCode, Command> pressMap = new HashMap<>();
    private Map<KeyCode, Command> releaseMap = new HashMap<>();
    public void bindPress(KeyCode key, Command cmd) { pressMap.put(key,
            cmd); }
    public void bindRelease(KeyCode key, Command cmd) { releaseMap.put(key,
            cmd); }
    public void handle(KeyEvent event) {
        if (event.getEventType() == KeyEvent.KEY_PRESSED) {
            Command c = pressMap.get(event.getCode()); if (c != null)
                c.execute();
        } else if (event.getEventType() == KeyEvent.KEY_RELEASED) {
            Command c = releaseMap.get(event.getCode()); if (c != null)
                c.execute();
        }
    }
}
