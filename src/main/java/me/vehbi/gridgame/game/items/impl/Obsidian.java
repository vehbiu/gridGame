package me.vehbi.gridgame.game.items.impl;

import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;

public class Obsidian extends Item {
    public Obsidian() {
        super("Obsidian", "❌", "Non-exploding, permanent block.");
    }
//    public Obsidian(Player owner) {
//        super("Obsidian", "❌", owner, "Non-exploding, permanent block.");
//    }

    @Override
    public void _onMouseClick(int x, int y) {
    }

    @Override
    public int getPrice() {
        return 150;
    }
}
