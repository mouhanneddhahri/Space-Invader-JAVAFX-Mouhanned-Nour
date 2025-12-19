package com.galactic.patterns.strategy;

import com.galactic.patterns.composite.EntityGroup;
public interface ShootingStrategy {
    void shoot(double x, double y, EntityGroup world);
}
