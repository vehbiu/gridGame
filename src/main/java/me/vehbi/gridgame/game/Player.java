package me.vehbi.gridgame.game;

import me.vehbi.gridgame.game.items.Item;
import me.vehbi.gridgame.game.items.impl.ExplodingItem;
import me.vehbi.gridgame.game.items.impl.Obstacle;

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

    public String toString() {
        return name;
    }
}
