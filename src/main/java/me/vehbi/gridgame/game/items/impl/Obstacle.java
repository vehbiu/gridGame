package me.vehbi.gridgame.game.items.impl;

import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;

public class Obstacle extends Item {
    public Obstacle() {
        super("Obstacle", "O", "Blocks the path");
    }
    public Obstacle(Player owner) {
        super("Obstacle", "O", owner, "Blocks the path");
    }

    @Override
    public void _onMouseClick(final int x, final int y) {
        System.out.println("Obstacle clicked at (" + x + ", " + y + ")");
    }

    @Override
    public int getPrice() {
        return 10;
    }


}
