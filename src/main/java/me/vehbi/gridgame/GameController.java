package me.vehbi.gridgame;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import me.vehbi.gridgame.game.BoardItem;
import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.impl.Obstacle;
import me.vehbi.gridgame.util.NotifUtil;
import me.vehbi.gridgame.views.PlayerPicker;
import me.vehbi.gridgame.views.ShopView;

import java.util.ArrayList;

public class GameController {
    @FXML
    private GridPane gPane;
    public final static Cursor disabledCursor = Cursor.cursor("https://upload.wikimedia.org/wikipedia/commons/thumb/5/5f/Red_X.svg/2048px-Red_X.svg.png");
    public static boolean IS_MOVING = false;
    public final static int SIZE = 20;
    public final static BoardItem[][] board = new BoardItem[SIZE][SIZE];

    @FXML
    private void initialize() {
//        for (int i = 1; i < 10 + 1; i ++) {
//            String name = NotifUtil.showInput("Enter player " + i + " name");
//            if (name == null || name.isEmpty()) {
//                if (PlayerPicker.getPlayers().size() < 2) {
//                    NotifUtil.showError("You must have at least 2 players");
//                    i--;
//                    continue;
//                }
//                break;
//            }
//            PlayerPicker.addPlayer(new Player(name));
//        }
        PlayerPicker.addPlayer(new Player("Player 1"));
        PlayerPicker.addPlayer(new Player("Player 2"));
        PlayerPicker.addPlayer(new Player("Player 3"));
        PlayerPicker.addPlayer(new Player("Player 4"));
        PlayerPicker.addPlayer(new Player("Player 5"));
        PlayerPicker.setCurrent(PlayerPicker.getRandom());


        PlayerPicker.start();
        ShopView.start();

        for (int i = 0; i < SIZE; i ++) {
            for (int j = 0; j < SIZE; j++) {
                Button btn = new Button();
                btn.setFont(Font.font("Verdana", FontWeight.BLACK,15));
                btn.setText("");
                btn.setMinSize(40, 40);
                btn.setPrefSize(40, 40);
                board[j][i] = new BoardItem(btn, j, i);
                if ((Math.random() < 0.1) && !board[j][i].isBorder()) {
                    board[j][i].setItem(new Obstacle());
                }
//                System.out.println(btn.getStylesheets());
                btn.getStyleClass().add("grid-btn");
                final int x = j;
                final int y = i;
                if (board[j][i].isBorder()) {
                    btn.setCursor(Cursor.HAND);
                    btn.getStyleClass().add("border");
                    btn.setOnMouseClicked(e -> {
                        if (IS_MOVING) return;
                        board[x][y].moveWithTimer();
                        PlayerPicker.reloadData();
//                        PlayerPicker.next();
                    });
                } else {
                    btn.setOnMouseClicked(e -> {
//                        System.out.println("=".repeat(20));
//                        System.out.printf("Clicked (%d, %d)\n", x, y);
//                        System.out.println("=".repeat(20));
                        if (board[x][y].getItem() != null) {
                            board[x][y].getItem().onMouseClick(x, y);
                        }
                    });
                    btn.setCursor(disabledCursor);
                }
                gPane.add(btn, j, i);
            }
        }
    }
}