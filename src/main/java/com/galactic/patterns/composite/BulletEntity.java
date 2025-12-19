package com.galactic.patterns.composite;
import com.galactic.view.Renderer;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
public class BulletEntity extends GameEntity {
    private boolean isPlayerBullet;
    private double speed;
    public BulletEntity(double x, double y, boolean isPlayerBullet) {
        super(x, y, 6, 20, "BULLET");
        this.isPlayerBullet = isPlayerBullet;
        this.type = isPlayerBullet ? "PLAYER_BULLET" : "ENEMY_BULLET";
        this.speed = isPlayerBullet ? 600 : 300;
    }
    @Override
    public void update(double deltaTime) {
        if (isPlayerBullet) y -= speed * deltaTime; else y += speed *
                deltaTime;
        if (y < -50 || y > 1000) setAlive(false);
    }
    @Override
    public void render(GraphicsContext gc) {
        Color c = isPlayerBullet ? Color.YELLOW : Color.RED;
        Renderer.drawLaser(gc, x, y, w, h, c);
    }
}