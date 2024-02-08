package me.vehbi.gridgame;

import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import me.vehbi.gridgame.game.BoardItem;
import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.util.NotifUtil;
import me.vehbi.gridgame.views.PlayerPicker;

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
        for (int i = 1; i < 10 + 1; i ++) {
            String name = NotifUtil.showInput("Enter player " + i + " name");
            if (name == null || name.isEmpty()) {
                if (PlayerPicker.players.getItems().size() < 2) {
                    NotifUtil.showError("You must have at least 2 players");
                    i--;
                    continue;
                }
                break;
            }
            PlayerPicker.players.getItems().add(new Player(name));
        }
        PlayerPicker.start();

        for (int i = 0; i < SIZE; i ++) {
            for (int j = 0; j < SIZE; j++) {
                Button btn = new Button();
                btn.setText("");
                btn.setMinSize(40, 40);
                btn.setPrefSize(40, 40);
                board[i][j] =  new BoardItem(btn, i, j);
                System.out.println(btn.getStylesheets());
                btn.getStyleClass().add("grid-btn");
                if (board[i][j].isBorder()) {
                    btn.setCursor(Cursor.HAND);
                    btn.getStyleClass().add("border");
                    final int x = i;
                    final int y = j;
                    btn.setOnMouseClicked(e -> {
                        System.out.println("X, Y");
                        System.out.println(x);
                        System.out.println(y);
                        System.out.println("Clicked");
                        board[x][y].moveWithTimer();
                    });
                } else {
                    System.out.println("Setting cursor to disabled");
                    btn.setCursor(disabledCursor);
                }
                gPane.add(btn, j, i);
            }
        }
    }
//
//    public static void render() {
//        for (int i = 0; i < SIZE; i ++) {
//            for (int j = 0; j < SIZE; j++) {
//                board[i][j] = boardData[i][j];
//            }
//        }
//
//    }

//    private final void update() {
//        for (int i = 0; i < SIZE; i ++) {
//            for (int j = 0; j < SIZE; j++) {
//            }
//        }
//    }
}