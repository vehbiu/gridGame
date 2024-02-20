package me.vehbi.gridgame.game;

import me.vehbi.gridgame.game.items.Item;
import me.vehbi.gridgame.views.PlayerPicker;

public class OwnedItem {
    private final Item item;
    private int count;

    public OwnedItem(Item item, int count) {
        this.item = item;
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public Item getItem() {
        return item;
    }

    public void add(int n) {
        count += n;
    }

    public void remove(int n) {
        count -= n;
    }

    public String toString() {
        return item.getSymbol() + " x" + count;
    }
}
