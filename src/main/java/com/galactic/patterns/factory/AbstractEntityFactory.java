package com.galactic.patterns.factory;

import com.galactic.patterns.composite.EntityGroup;
import com.galactic.patterns.composite.GameEntity;
public interface AbstractEntityFactory {
    GameEntity createPlayer(double x, double y);
    GameEntity createEnemy(double x, double y, EntityGroup world);
}

