package me.vehbi.gridgame.game;

import me.vehbi.gridgame.game.items.Item;

public record OwnedItem(Item item, int count) {
    public String toString() {
        return item.getSymbol() + " x" + count;
    }
}
