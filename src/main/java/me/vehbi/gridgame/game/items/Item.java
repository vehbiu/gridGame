package me.vehbi.gridgame.game.items;

import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.util.NotifUtil;
import me.vehbi.gridgame.views.PlayerPicker;

import java.awt.*;
import java.util.Objects;

public abstract class Item {
    private final String symbol;
    private final String name;
    private final Player owner;
    private final String description;

    protected Item(final String name, final String symbol, final String description) {
        this.name = name;
        this.symbol = symbol;
        this.description = description;
        this.owner = PlayerPicker.getSelected();
    }

    protected Item(String name, String symbol, Player owner, final String description) {
        this.name = name;
        this.symbol = symbol;
        this.description = description;
        this.owner = owner;
    }

    public void onMouseClick(final int x, final int y) {
        if (this.owner != PlayerPicker.getSelected()) {
            NotifUtil.showError("You don't own this item!");
            return;
        }
        _onMouseClick(x, y);
    }

    ;

    public String getName() {
        return name;
    }

    public abstract void _onMouseClick(final int x, final int y);

    public String getSymbol() {
        return symbol;
    }

    public abstract int getPrice();

    public Player getOwner() {
        return owner;
    }

    public String toString() {
        return name + " - " + symbol + " - $" + getPrice();
    }


    public String getDescription() {
        return description;
    }
}
