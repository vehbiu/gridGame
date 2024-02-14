package me.vehbi.gridgame.game.items;

public abstract class Item {
    private final String symbol;

    public abstract void onMouseClick(final int x, final int y);
    protected Item(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }
}
