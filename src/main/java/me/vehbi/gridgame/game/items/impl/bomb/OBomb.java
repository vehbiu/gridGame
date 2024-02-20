package me.vehbi.gridgame.game.items.impl.bomb;

import javafx.animation.AnimationTimer;
import javafx.scene.text.Font;
import me.vehbi.gridgame.GameController;
import me.vehbi.gridgame.game.BoardItem;
import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;
import me.vehbi.gridgame.views.PlayerPicker;

public class OBomb extends Item {
    public OBomb() {
        super("OtBomb", "\uD83D\uDCA3", "Except your items");
    }

    public OBomb(Player owner) {
        super("OtBomb", "\uD83D\uDCA3", owner, "Bomb, Except your items");
    }


    @Override
    public void _onMouseClick(final int x, final int y) {
        GameController.board[x][y].setItem(null);
        for (int i = 0; i < GameController.SIZE; i++) {
            for (int j = 0; j < GameController.SIZE; j++) {
                if (Math.abs(i - x) >= Bomb.RADIUS || Math.abs(j - y) >= Bomb.RADIUS) continue;
                final BoardItem bi = GameController.board[i][j];
                int finalI = i;
                int finalJ = j;
                (new AnimationTimer() {
                    private final long runAt = System.nanoTime() + Math.abs(finalI - x) * Bomb.ANIMATION_TIME + Math.abs(finalJ - y) * Bomb.ANIMATION_TIME;

                    @Override
                    public void handle(long l) {
                        if (l < runAt) return;
                        if (Bomb.isBlackListed(bi.getItem())) {
                            System.out.println("ITS WHITELIST");
                            bi.getButton().setStyle("-fx-background-color: #ff0000");
                        }
                        final Font oldFont = bi.getButton().getFont();
                        if (bi.getItem() != null && !bi.getItem().getOwner().equals(PlayerPicker.getSelected()) && Bomb.isBlackListed(bi.getItem())) {
                            bi.getButton().setStyle("-fx-background-color: #00ff00");
                            bi.getButton().setFont(new Font(oldFont.getName(), 10));
                            bi.getButton().setText("+25");
                            PlayerPicker.getSelected().addScore(25);
                            PlayerPicker.reloadData();
                        }
                        (new AnimationTimer() {
                            private final long runAt = System.nanoTime() + Bomb.ANIMATION_TIME * Bomb.RADIUS;

                            @Override
                            public void handle(long l) {
                                if (l < runAt) return;
                                if (!Bomb.isBlackListed(bi.getItem())) {
                                    bi.getButton().setStyle("");
                                }
                                if (bi.getItem() != null && !bi.getItem().getOwner().equals(PlayerPicker.getSelected()) && Bomb.isBlackListed(bi.getItem())) {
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


    }

    @Override
    public int getPrice() {
        return 30;
    }

}
