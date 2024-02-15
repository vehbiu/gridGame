package me.vehbi.gridgame.game.items.impl;

import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;

public class Normal extends Item {
    public Normal() {
        super("Obstacle", "X");
    }
    public Normal(Player owner) {
        super("Obstacle", "X", owner);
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
