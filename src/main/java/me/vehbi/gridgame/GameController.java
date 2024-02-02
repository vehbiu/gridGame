package me.vehbi.gridgame;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import me.vehbi.gridgame.game.BoardItem;

public class GameController {
    @FXML
    private GridPane gPane;
    public final static int SIZE = 20;
    private final static BoardItem[][] board = new BoardItem[SIZE][SIZE];

    @FXML
    private void initialize() {
        for (int i = 0; i < SIZE; i ++) {
            for (int j = 0; j < SIZE; j++) {
                Button btn = new Button();
                btn.setText("X");
                btn.setMinSize(40, 40);
                btn.setPrefSize(40, 40);
                board[i][j] =  new BoardItem(btn, i, j);
                System.out.println(btn.getStylesheets());
               btn.getStyleClass().add("grid-btn");
                if (board[i][j].isBorder()) {
                    btn.getStyleClass().add("border");
                    final int x = i;
                    final int y = j;
                    btn.setOnMouseClicked(e -> {
                        System.out.println("X, Y");
                        System.out.println(x);
                        System.out.println(y);
                        System.out.println("Clicked");
                    });
                }
//                if (board[i][j].isBorder()) {
//                    btn.setMinSize(10, 10);
//                    btn.setMaxSize(10, 10);
//                    btn.setPrefSize(10, 10);
//                    System.out.println(btn.getPrefHeight());
//                    System.out.println(btn.getPrefWidth());
//                }
                gPane.add(btn, j, i);
            }
        }
    }

//    private final void update() {
//        for (int i = 0; i < SIZE; i ++) {
//            for (int j = 0; j < SIZE; j++) {
//            }
//        }
//    }
}