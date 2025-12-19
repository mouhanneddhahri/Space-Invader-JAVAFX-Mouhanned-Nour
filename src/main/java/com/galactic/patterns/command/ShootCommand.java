package com.galactic.patterns.command;

import com.galactic.patterns.composite.PlayerEntity;
import com.galactic.patterns.composite.EntityGroup;
public class ShootCommand implements Command {
    private PlayerEntity player;
    private EntityGroup world;
    public ShootCommand(PlayerEntity player, EntityGroup world) {
        this.player = player; this.world = world;
    }
    @Override
    public void execute() { player.shoot(world); }
}
