package com.galactic.patterns.command;

import com.galactic.patterns.composite.PlayerEntity;
public class MoveLeftCommand implements Command {
    private PlayerEntity player;

    public MoveLeftCommand(PlayerEntity player) { this.player = player; }
    @Override
    public void execute() { player.startMovingLeft(); }
}