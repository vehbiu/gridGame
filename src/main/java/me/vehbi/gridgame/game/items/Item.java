package me.vehbi.gridgame.game.items;

public abstract class Item {
    private final String symbol;

    public abstract void onMouseClick(int x, int y);
    protected Item(String name) {
        this.symbol = name;
    }

    public String getSymbol() {
        return symbol;
    }
}
