package me.vehbi.gridgame.game.items.impl;
import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;

public class Knife extends Item {
    public Knife() {
        super("Knife", "\uD83D\uDD2A", "Breaks all obstacles in the path.");
    }
//    public Knife(Player owner) {
//        super("Knife", "\uD83D\uDD2A", owner, "Breaks all obstacles in the path.");
//    }

    @Override
    public void _onMouseClick(final int x, final int y) {
    }

    @Override
    public int getPrice() {
        return 60;
    }


}

