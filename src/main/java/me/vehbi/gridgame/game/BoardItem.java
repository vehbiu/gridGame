package me.vehbi.gridgame.game;

import javafx.animation.AnimationTimer;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import me.vehbi.gridgame.GameController;

import java.util.concurrent.atomic.AtomicInteger;

enum BorderPos {
    TOP, BOTTOM, RIGHT, LEFT;
}

public class BoardItem {
    private final Button button;
    private int x;
    private int y;
    public BoardItem(Button button, int x, int y) {
        this.button = button;
        this.x = x;
        this.y = y;
    }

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

    public BorderPos getBorderPos() {
        if (isTop()) {
            return BorderPos.TOP;
        } else if (isBottom()) {
            return BorderPos.BOTTOM;
        } else if (isLeft()) {
            return BorderPos.LEFT;
        } else {
            return BorderPos.RIGHT;
        }
    }

    public void moveWithTimer() {
        final BorderPos startedPos = getBorderPos();
        final long[] lastWent = {System.currentTimeMillis() + 500};
        AtomicInteger newX = new AtomicInteger(x);
        AtomicInteger newY = new AtomicInteger(y);
        for (int i = 0; i < GameController.SIZE; i++) {
            for (int j = 0; j < GameController.SIZE; j++) {
                GameController.board[i][j].getButton().setCursor(GameController.disabledCursor);
                GameController.board[i][j].getButton().setDisable(true);
            }
        }
        (new AnimationTimer() {
            @FXML
            private void _stop() {
                GameController.IS_MOVING = true;
                for (int i = 0; i < GameController.SIZE; i++) {
                    for (int j = 0; j < GameController.SIZE; j++) {
                        GameController.board[i][j].getButton().setCursor(null);
                        GameController.board[i][j].getButton().setDisable(false);
                    }
                }
                stop();
            }

            @Override
            public void handle(long l) {
                System.out.println(l);
                if (System.currentTimeMillis() - lastWent[0] < 250) {
                    return;
                }
                GameController.IS_MOVING = true;
                lastWent[0] = System.currentTimeMillis();

                System.out.println("Okay going");
                if (startedPos == BorderPos.TOP) {
                    if (newX.get() < GameController.SIZE - 1) {
                        if (newX.get() != 0) {
                            GameController.board[newX.get() - 1][y].getButton().setText("");
                        }
                        GameController.board[newX.getAndIncrement()][y].getButton().setText("X");
                    } else {
                        _stop();
                    }
                } else if (startedPos == BorderPos.RIGHT) {
                    if (newY.get() > 0) {
                        if (newY.get() != GameController.SIZE - 1) {
                            GameController.board[x][newY.get() + 1].getButton().setText("");
                        }
                        GameController.board[x][newY.getAndDecrement()].getButton().setText("X");
                    } else {
                        _stop();
                    }
                } else if (startedPos == BorderPos.BOTTOM) {
                    if (newX.get() > 0) {
                        if (newX.get() != GameController.SIZE - 1) {
                            GameController.board[newX.get() + 1][y].getButton().setText("");
                        }
                        GameController.board[newX.getAndDecrement()][y].getButton().setText("X");
                    } else {
                        _stop();
                    }
                } else if (startedPos == BorderPos.LEFT) {
                    if (newY.get() < GameController.SIZE - 1) {
                        if (newY.get() != 0) {
                            GameController.board[x][newY.get() - 1].getButton().setText("");
                        }
                        GameController.board[x][newY.getAndIncrement()].getButton().setText("X");
                    } else {
                        _stop();
                    }
                }
            }
        }).start();

    }
}
