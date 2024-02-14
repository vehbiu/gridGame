package me.vehbi.gridgame.game.items.impl;

import me.vehbi.gridgame.game.items.Item;

public class Obstacle extends Item {
    public Obstacle() {
        super("-");
    }

    @Override
    public void onMouseClick(final int x, final int y) {
        System.out.println("Obstacle clicked at (" + x + ", " + y + ")");
    }


}
