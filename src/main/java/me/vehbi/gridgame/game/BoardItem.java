package me.vehbi.gridgame.game;

import javafx.animation.AnimationTimer;
import javafx.scene.control.Button;
import me.vehbi.gridgame.Application;
import me.vehbi.gridgame.GameController;

public class BoardItem {
    private final Button button;
    private final int x;
    private final int y;
    public BoardItem(Button button, int x, int y) {
        this.button = button;
        this.x = x;
        this.y = y;
    }

    public Button getButton() {
        return button;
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
        return x == 0;
    }
    public boolean isBottom() {
        return x == (GameController.SIZE - 1);
    }
    public boolean isLeft() {
        return y == 0;
    }
    public boolean isRight() {
        return y == (GameController.SIZE - 1);
    }

    public static void moveWithTimer(int x, int y, int x2, int y2) {
        (new AnimationTimer() {

            @Override
            public void handle(long l) {
            }
        }).start();

    }
}
