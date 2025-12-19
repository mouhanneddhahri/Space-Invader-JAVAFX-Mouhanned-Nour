package com.galactic.patterns.composite;
import com.galactic.patterns.strategy.ShootingStrategy;
import com.galactic.patterns.strategy.SingleShotStrategy;
import com.galactic.view.Renderer;
import com.galactic.utils.Logger;
import javafx.scene.canvas.GraphicsContext;
public class PlayerEntity extends GameEntity {
    private ShootingStrategy shootingStrategy;
    private double velocityX = 0;
    private static final double SPEED = 600;
    private boolean movingLeft = false;
    private boolean movingRight = false;
    public PlayerEntity(double x, double y) {
        super(x,y,50,50,"PLAYER");
        this.shootingStrategy = new SingleShotStrategy();
        this.health = 3;
    }
    public void setShootingStrategy(ShootingStrategy s) {
        this.shootingStrategy = s; }
    public void shoot(EntityGroup world) { shootingStrategy.shoot(x + w/2,
            y, world); }
    public void startMovingLeft() { movingLeft = true; }
    public void stopMovingLeft() { movingLeft = false; }
    public void startMovingRight() { movingRight = true; }
    public void stopMovingRight() { movingRight = false; }
    @Override
    public void update(double deltaTime) {
        velocityX = 0;
        if(movingLeft) velocityX -= SPEED;
        if(movingRight) velocityX += SPEED;
        x += velocityX * deltaTime;
        if (x < 0) x = 0;
        if (x > 800 - w) x = 800 - w;
    }
    @Override
    public void render(GraphicsContext gc) { Renderer.drawNeonPlayer(gc, x,
            y, w, h); }
    public int getHealth() { return health; }


    public void handleMovement(boolean left, boolean right) {
        movingLeft = left;
        movingRight = right;
    }

}