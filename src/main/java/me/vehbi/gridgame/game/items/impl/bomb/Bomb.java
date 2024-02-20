package me.vehbi.gridgame.game.items.impl.bomb;

import javafx.animation.AnimationTimer;
import javafx.scene.text.Font;
import me.vehbi.gridgame.GameController;
import me.vehbi.gridgame.game.BoardItem;
import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;
import me.vehbi.gridgame.game.items.impl.Obsidian;
import me.vehbi.gridgame.views.PlayerPicker;

public class Bomb extends Item {
    public static final int RADIUS = 3;
    public final static long ANIMATION_TIME = 100_000_000L;

    //    public final static Item[] blackList = new Item[]{new Obsidian()};
    public static boolean isBlackListed(Item item) {
        return item instanceof Obsidian;
    }
//        if (item == null) return true;
//        for (Item i : blackList) {
//            if (i instanceof Obsidian && item instanceof Obsidian) return false;
//        }
//        return true;
//    }
    public Bomb() {
        super("Bomb", "\uD83D\uDCA3", "Explodes in a 3x3 radius");
    }

    public Bomb(Player owner) {
        super("Bomb", "\uD83D\uDCA3", owner, "Explodes in a 3x3 radius");
    }


    @Override
    public void _onMouseClick(final int x, final int y) {
        for (int i = 0; i < GameController.SIZE; i++) {
            for (int j = 0; j < GameController.SIZE; j++) {
                if (Math.abs(i - x) >= RADIUS || Math.abs(j - y) >= RADIUS) continue;
                final BoardItem bi = GameController.board[i][j];
                int finalI = i;
                int finalJ = j;
                (new AnimationTimer() {
                    private final long runAt = System.nanoTime() + Math.abs(finalI - x) * ANIMATION_TIME + Math.abs(finalJ - y) * ANIMATION_TIME;

                    @Override
                    public void handle(long l) {
                        if (l < runAt) return;
                        if (!Bomb.isBlackListed(bi.getItem())) {
                            bi.getButton().setStyle("-fx-background-color: #ff0000");
                        }
                        final Font oldFont = bi.getButton().getFont();
                        if (bi.getItem() != null && !isBlackListed(bi.getItem())) {
                            bi.getButton().setStyle("-fx-background-color: #00ff00");
                            bi.getButton().setFont(new Font(oldFont.getName(), 10));
                            bi.getButton().setText("+25");
                            PlayerPicker.getSelected().addScore(25);
                            PlayerPicker.reloadData();
                        }
                        (new AnimationTimer() {
                            private final long runAt = System.nanoTime() + ANIMATION_TIME * RADIUS;

                            @Override
                            public void handle(long l) {
                                if (l < runAt) return;
                                if (!Bomb.isBlackListed(bi.getItem())) {
                                    bi.getButton().setStyle("");
                                }
                                if (bi.getItem() != null && !isBlackListed(bi.getItem())) {
                                    bi.getButton().setFont(oldFont);
                                    bi.getButton().setText("");
                                    bi.setItem(null);
                                }
                                bi.setOccupied(false);
                                stop();
                            }
                        }).start();
                        stop();
                    }
                }).start();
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
