package com.galactic.patterns.strategy;

import com.galactic.patterns.composite.EntityGroup;
import com.galactic.patterns.factory.ProjectileFactory;
public class SingleShotStrategy implements ShootingStrategy {
    @Override
    public void shoot(double x, double y, EntityGroup world) {
        world.add(ProjectileFactory.createPlayerBullet(x - 2.5, y - 10));
    }
}
