package me.vehbi.gridgame.game.items.impl;

import me.vehbi.gridgame.game.items.Item;

public class Normal extends Item {
    public Normal() {
        super("X");
    }

    @Override
    public void onMouseClick(final int x, final int y) {
        System.out.println("Obstacle clicked at (" + x + ", " + y + ")");
    }

}
