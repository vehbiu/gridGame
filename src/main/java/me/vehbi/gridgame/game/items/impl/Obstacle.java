package me.vehbi.gridgame.game.items.impl;

import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;

public class Obstacle extends Item {
    public Obstacle() {
        super("Obstacle", "-");
    }
    public Obstacle(Player owner) {
        super("Obstacle", "-", owner);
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
