package com.galactic.patterns.state;

import com.galactic.core.GameEngine;
import com.galactic.view.Renderer;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
public class PauseState implements GameState {
    private GameState previous;
    public PauseState(GameState previous) { this.previous = previous; }
    @Override
    public void onEnter(GameEngine context) {}
    @Override
    public void update(GameEngine context, double deltaTime) {}
    @Override
    public void render(GameEngine context, GraphicsContext gc) {
        previous.render(context, gc);
        gc.setFill(Color.rgb(0,0,0,0.5));
        gc.fillRect(0, 0, context.getWidth(), context.getHeight());
        gc.setFill(Color.YELLOW);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFont(new Font("Arial", 40));
        gc.fillText("PAUSED", context.getWidth() / 2, context.getHeight() /
                2);
    }
    @Override
    public void handleInput(GameEngine context, KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) context.setState(previous);
    }@Override
    public void onExit() {}
}
