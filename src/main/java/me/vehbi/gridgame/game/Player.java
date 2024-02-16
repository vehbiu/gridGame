package me.vehbi.gridgame.game;

import me.vehbi.gridgame.game.items.Item;
import me.vehbi.gridgame.game.items.impl.ExplodingItem;
import me.vehbi.gridgame.game.items.impl.Obstacle;
import me.vehbi.gridgame.views.PlayerPicker;

import java.util.ArrayList;

public class Player {
    private final String name;
    private int score;
    private final ArrayList<OwnedItem> items = new ArrayList<>();

    public Player(String name) {
        this.name = name;
        this.score = 0;
        items.add(new OwnedItem(new Obstacle(this), Math.max(1, (int) (Math.random() * 10))));
        items.add(new OwnedItem(new ExplodingItem(this), Math.max(1, (int) (Math.random() * 10))));
    }

    public void addItem(Item item) {
        for (OwnedItem ownedItem : items) {
            if (ownedItem.getItem().equals(item)) {
                ownedItem.add(1);
                return;
            }
        }
        items.add(new OwnedItem(item, 1));
    }

    public void removeItem(Item item) {
        for (OwnedItem ownedItem : items) {
            if (ownedItem.getItem().equals(item)) {
                ownedItem.remove(1);
                if (ownedItem.getCount() == 0) {
                    items.remove(ownedItem);
                    System.out.println("Removed " + item.toString() + " from " + name);
                    PlayerPicker.reloadData();
                }
                return;
            }
        }
    }

    public ArrayList<OwnedItem> getItems() {
        return items;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void addScore(int score) {
        this.score += score;
    }

    public String toString() {
        return name;
    }
}
