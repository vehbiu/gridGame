package me.vehbi.gridgame.game;

import javafx.scene.paint.Color;
import me.vehbi.gridgame.game.items.Item;
import me.vehbi.gridgame.game.items.impl.bomb.Bomb;
import me.vehbi.gridgame.game.items.impl.Obstacle;
import me.vehbi.gridgame.views.PlayerPicker;

import java.util.ArrayList;

public class Player {
    private final String name;
    private int score;
    private final ArrayList<OwnedItem> items = new ArrayList<>();
    private final Color color;

    public Player(String name) {
        this.name = name;
        this.score = 0;
        this.color = Color.color(Math.random(), Math.random(), Math.random());
        items.add(new OwnedItem(new Obstacle(this), Math.max(1, (int) (Math.random() * 10))));
        items.add(new OwnedItem(new Bomb(this), Math.max(1, (int) (Math.random() * 10))));
    }

    public void addItem(Item item) {
        for (OwnedItem ownedItem : items) {
            if (ownedItem.getItem().equals(item)) {
                ownedItem.add(1);
                return;
            }
        }
        items.add(new OwnedItem(item, 1));
        PlayerPicker.reloadData();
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

    public Color getColor() {
        return color;
    }

    public String getColorHex() {
        return String.format("#%02x%02x%02x", (int) (color.getRed() * 255), (int) (color.getGreen() * 255), (int) (color.getBlue() * 255));
    }
}
