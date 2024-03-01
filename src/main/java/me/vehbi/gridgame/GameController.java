package me.vehbi.gridgame;

import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import me.vehbi.gridgame.game.BoardItem;

public class GameController {
    @FXML
    private GridPane gPane;
    public final static Cursor disabledCursor = Cursor.cursor("https://upload.wikimedia.org/wikipedia/commons/thumb/5/5f/Red_X.svg/2048px-Red_X.svg.png");
    public final static int SIZE = 20;
    public final static BoardItem[][] board = new BoardItem[SIZE][SIZE];

    @FXML
    private void initialize() {

        for (int i = 0; i < SIZE; i ++) {
            for (int j = 0; j < SIZE; j++) {
                Button btn = new Button();
                btn.setFont(Font.font("Verdana", FontWeight.BLACK,15));
                btn.setText("");
                btn.setMinSize(40, 40);
                btn.setPrefSize(40, 40);
                board[j][i] = new BoardItem(btn, j, i);
                btn.getStyleClass().add("grid-btn");
                final int x = j;
                final int y = i;
                btn.setCursor(Cursor.HAND);
                btn.getStyleClass().add("border");
                btn.setOnMouseClicked(e -> {
                    if (!board[x][y].isBuilding()) {
                        board[x][y].setBuilding(true);
                    } else {
                        board[x][y].spawnPlayer();
                    }
                });
                gPane.add(btn, j, i);
            }
        }
    }
}