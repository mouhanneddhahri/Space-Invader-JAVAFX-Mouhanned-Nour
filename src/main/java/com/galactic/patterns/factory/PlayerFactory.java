package com.galactic.patterns.factory;

import com.galactic.patterns.composite.EntityGroup;
import com.galactic.patterns.composite.GameEntity;
import com.galactic.patterns.composite.PlayerEntity;
public class PlayerFactory implements AbstractEntityFactory {
    @Override
    public GameEntity createPlayer(double x, double y) { return new
            PlayerEntity(x, y); }
    @Override
    public GameEntity createEnemy(double x, double y, EntityGroup world) {return null; }
}