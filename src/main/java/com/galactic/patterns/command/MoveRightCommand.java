package com.galactic.patterns.command;

import com.galactic.patterns.composite.PlayerEntity;
public class MoveRightCommand implements Command {
    private PlayerEntity player;
    public MoveRightCommand(PlayerEntity player) { this.player = player; }
    @Override
    public void execute() { player.startMovingRight(); }
}
