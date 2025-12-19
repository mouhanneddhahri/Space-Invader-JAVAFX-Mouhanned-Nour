package com.galactic.patterns.factory;

import com.galactic.patterns.composite.EntityGroup;
import com.galactic.patterns.composite.EnemyEntity;
import com.galactic.patterns.composite.GameEntity;
public class EnemyFactory implements AbstractEntityFactory {
    @Override
    public GameEntity createPlayer(double x, double y) { return null; }
    @Override
    public GameEntity createEnemy(double x, double y, EntityGroup world) {
        return new EnemyEntity(x, y, world);
    }
}
