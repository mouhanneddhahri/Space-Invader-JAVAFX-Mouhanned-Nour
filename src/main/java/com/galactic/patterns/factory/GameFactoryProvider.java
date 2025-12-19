package com.galactic.patterns.factory;

public class GameFactoryProvider {
    private static final PlayerFactory playerFactory = new PlayerFactory();
    private static final EnemyFactory enemyFactory = new EnemyFactory();
    public static PlayerFactory getPlayerFactory() { return playerFactory; }
    public static EnemyFactory getEnemyFactory() { return enemyFactory; }
}

