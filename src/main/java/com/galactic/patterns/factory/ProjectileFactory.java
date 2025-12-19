package com.galactic.patterns.factory;

import com.galactic.patterns.composite.BulletEntity;
import com.galactic.patterns.composite.GameEntity;
public class ProjectileFactory {
    public static GameEntity createPlayerBullet(double x, double y) { return
            new BulletEntity(x, y, true); }
    public static GameEntity createEnemyBullet(double x, double y) { return
            new BulletEntity(x, y, false); }
}
