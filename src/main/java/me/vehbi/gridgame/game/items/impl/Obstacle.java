package me.vehbi.gridgame.game.items.impl;

import me.vehbi.gridgame.game.items.Item;

public class Obstacle extends Item {
    public Obstacle() {
        super("Obstacle");
    }

    @Override
    public void onMouseClick(int x, int y) {
        System.out.println("Obstacle clicked at (" + x + ", " + y + ")");
    }


}
