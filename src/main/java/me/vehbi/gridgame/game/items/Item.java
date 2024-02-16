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

    public void onMouseClick(final int x, final int y) {
        if (this.owner != PlayerPicker.getSelected()) {
            NotifUtil.showError("You don't own this item!");
            return;
        }
        _onMouseClick(x, y);
    };
    public abstract void _onMouseClick(final int x, final int y);
    protected Item(String name, String symbol) {
        this.name = name;
        this.symbol = symbol;
//        this.name = name;
        this.owner = PlayerPicker.getSelected();
    }

    protected Item(String name, String symbol, Player owner) {
        this.name = name;
        this.symbol = symbol;
        this.owner = owner;
    }

    public String getSymbol() {
        return symbol;
    }
    public abstract int getPrice();

    public String toString() {
        return name + " - " + symbol + " - $" + getPrice();
    }


}
