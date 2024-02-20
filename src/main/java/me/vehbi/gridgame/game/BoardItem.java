package me.vehbi.gridgame.game;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import me.vehbi.gridgame.GameController;
import me.vehbi.gridgame.game.items.Item;
import me.vehbi.gridgame.game.items.impl.Knife;
import me.vehbi.gridgame.game.items.impl.Obstacle;
import me.vehbi.gridgame.views.PlayerPicker;

import java.util.concurrent.atomic.AtomicInteger;


public class BoardItem {
    private final Button button;
    private int x;
    private int y;
    private Item item;

    public BoardItem(Button button, int x, int y) {
        this.button = button;
        this.x = x;
        this.y = y;
    }

    private boolean isOccupied = false;

    public Button getButton() {
        return button;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isBorder() {
        return x == 0 || x == (GameController.SIZE - 1) || y == 0 || y == (GameController.SIZE - 1);
    }

    public boolean isTop() {
        return y == 0;
    }

    public boolean isBottom() {
        return y == (GameController.SIZE - 1);
    }

    public boolean isLeft() {
        return x == 0;
    }

    public boolean isRight() {
        return x == (GameController.SIZE - 1);
//        return y == (GameController.SIZE - 1);

    }

    public Position getBorderPos() {
        if (isTop()) {
            return Position.TOP;
        } else if (isBottom()) {
            return Position.BOTTOM;
        } else if (isLeft()) {
            return Position.LEFT;
        } else {
            return Position.RIGHT;
        }
    }

    public void moveWithTimer() {
        final Position startedPos = getBorderPos();
        final long[] lastWent = {System.currentTimeMillis() - 500};
        AtomicInteger newX = new AtomicInteger(x);
        AtomicInteger newY = new AtomicInteger(y);
        for (int i = 0; i < GameController.SIZE; i++) {
            for (int j = 0; j < GameController.SIZE; j++) {
                GameController.board[i][j].getButton().setCursor(GameController.disabledCursor);
                if (!GameController.board[i][j].isBorder()) {
                    GameController.board[i][j].getButton().setDisable(true);
                }
            }
        }

        final OwnedItem oitem = PlayerPicker.getSelectedItem();
        PlayerPicker.getSelected().removeItem(oitem.getItem());

        final Item itm = oitem.getItem();
        (new AnimationTimer() {
            @FXML
            private void _stop() {
                GameController.IS_MOVING = false;
                for (int i = 0; i < GameController.SIZE; i++) {
                    for (int j = 0; j < GameController.SIZE; j++) {
                        GameController.board[i][j].getButton().setCursor(null);
                        GameController.board[i][j].getButton().setDisable(false);
                    }
                }
                GameController.board[newX.get()][newY.get()].setOccupied(true);
                stop();
            }

            @Override
            public void handle(long l) {
                if (System.currentTimeMillis() - lastWent[0] < 75) {
                    return;
                }
                GameController.IS_MOVING = true;
                lastWent[0] = System.currentTimeMillis();
                switch (startedPos) {
                    case BOTTOM -> {
                        if (newY.get() <= 0 || GameController.board[x][newY.get() - 1].cantMove(itm)) {
                            _stop();
                            return;
                        }
                        GameController.board[x][newY.get()].setItem(null);
                        GameController.board[x][newY.decrementAndGet()].setItem(itm);
                    }
                    case TOP -> {
                        if (newY.get() >= (GameController.SIZE - 1) || GameController.board[x][newY.get() + 1].cantMove(itm)) {
                            _stop();
                            return;
                        }
                        GameController.board[x][newY.get()].setItem(null);
                        GameController.board[x][newY.incrementAndGet()].setItem(itm);
                    }

                    case LEFT -> {
                        if (newX.get() >= (GameController.SIZE - 1) || GameController.board[newX.get() + 1][y].cantMove(itm)) {
                            _stop();
                            return;
                        }
                        GameController.board[newX.get()][y].setItem(null);
                        GameController.board[newX.incrementAndGet()][y].setItem(itm);
                    }

                    case RIGHT -> {
                        if (newX.get() <= 0 || GameController.board[newX.get() - 1][y].cantMove(item)) {
                            _stop();
                            return;
                        }
                        GameController.board[newX.get()][y].setItem(null);
                        GameController.board[newX.decrementAndGet()][y].setItem(itm);
                    }

                }

            }
        }).start();

        PlayerPicker.reloadData();

    }

    public boolean cantMove(Item _item) {
        if (_item instanceof Knife && !isBorder()) {
            PlayerPicker.getSelected().addScore(15);
            PlayerPicker.reloadData();
            System.out.println("Knife used");
            return false;
        }
        return isOccupied || isBorder() || item != null;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
//        set color
        this.button.setStyle(item == null ? "" : "-fx-background-color: " + item.getOwner().getColorHex());
//        System.out.println("Setting item " + item);
        this.button.setText(item == null ? "" : item.getSymbol());
    }
}
