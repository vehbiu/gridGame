package me.vehbi.gridgame.game.items.impl;

import javafx.animation.AnimationTimer;
import me.vehbi.gridgame.GameController;
import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;

import java.util.ArrayList;

public class ExplodingItem extends Item {
    public ExplodingItem() {
        super("Bomb", "\uD83D\uDCA3");
    }
    public ExplodingItem(Player owner) {
        super("Bomb", "\uD83D\uDCA3", owner);
    }
    public final static int PRICE = 50;
    private final int RADIUS = 3;
    final long ANIMATION_TIME = 100_000_000L;

    @Override
    public void _onMouseClick(final int x, final int y) {
//        System.out.println("Exploding item clicked at (" + x + ", " + y + ")");
//        final ArrayList<Item> nearItems = new ArrayList<>();
        for (int i = 0; i < GameController.SIZE; i++) {
            for (int j = 0; j < GameController.SIZE; j++) {
                if (Math.abs(i - x) < RADIUS && Math.abs(j - y) < RADIUS) {
                    Item item = GameController.board[i][j].getItem();
                    int finalI = i;
                    int finalJ = j;
                    (new AnimationTimer() {
                        private final long runAt = System.nanoTime() + Math.abs(finalI - x) * ANIMATION_TIME + Math.abs(finalJ - y) * ANIMATION_TIME;
                        @Override
                        public void handle(long l) {
                            if (l < runAt) return;
                            GameController.board[finalI][finalJ].getButton().setStyle("-fx-background-color: #ff0000");
                            (new AnimationTimer() {
                                private final long runAt = System.nanoTime() + ANIMATION_TIME * RADIUS;
                                @Override
                                public void handle(long l) {
                                    if (l < runAt) return;
                                    GameController.board[finalI][finalJ].getButton().setStyle("");
                                    GameController.board[finalI][finalJ].setItem(null);
                                    GameController.board[finalI][finalJ].setOccupied(false);
                                    stop();
                                }
                            }).start();
                            stop();
                        }
                    }).start();
//                    if (item != null) nearItems.add(item);
                }
            }
        }
//        for (int i = x - 1; i <= x + 1; i++) {
//            for (int j = y - 1; j <= y + 1; j++) {
//                if (i >= 0 && i < 10 && j >= 0 && j < 10) {
//                    System.out.println("Exploding item clicked at (" + i + ", " + j + ")");
//                    Item item = GameController.board[i][j].getItem();
//                    GameController.board[i][j].getButton().setStyle("-fx-background-color: #ff0000");
//                    if (item != null) nearItems.add(item);
//                }
//            }
//        }



//        System.out.println("Obstacle clicked at (" + x + ", " + y + ")");
    }

    @Override
    public int getPrice() {
        return 50;
    }

}
