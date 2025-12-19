package com.galactic.patterns.composite;
import com.galactic.patterns.factory.ProjectileFactory;
import com.galactic.view.Renderer;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
public class EnemyEntity extends GameEntity {
    private double timeAlive = 0;
    private double startX;
    private EntityGroup worldRef;
    private int health;
    public EnemyEntity(double x, double y, EntityGroup worldRef) {
        super(x, y, 40, 40, "ENEMY");
        this.startX = x;
        this.worldRef = worldRef;
        this.health = 2;
    }
    @Override
    public void update(double deltaTime) {
        timeAlive += deltaTime;
        y += 60 * deltaTime;
        x = startX + Math.sin(timeAlive * 3) * 50;
        if (Math.random() < 0.006) {
            worldRef.add(ProjectileFactory.createEnemyBullet(x + w/2, y +
                    h));
        }
    }
    @Override
    public void render(GraphicsContext gc) {
        Renderer.drawNeonEnemy(gc, x, y, w, h, Color.MAGENTA);
    }
    @Override
    public void takeDamage(int amount) {
        super.takeDamage(amount);
        if (!isAlive) {
// spawn particles handled by PlayingState
        }
    }
}