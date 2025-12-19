package com.galactic.patterns.state;

import com.galactic.core.GameEngine;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;

// --- INTERFACE ---
public interface GameState {
    void onEnter(GameEngine context);
    void update(GameEngine context, double deltaTime);
    void render(GameEngine context, GraphicsContext gc);
    void handleInput(GameEngine context, KeyEvent event);
    void onExit();
}
