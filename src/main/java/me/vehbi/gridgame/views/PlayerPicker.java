package me.vehbi.gridgame.views;

import javafx.scene.Scene;
import javafx.stage.Stage;
import me.vehbi.gridgame.Application;
import me.vehbi.gridgame.game.Player;

import javafx.scene.control.ListView;

public final class PlayerPicker extends Application {
    public static final javafx.scene.control.ListView<Player> players = new ListView<>();
    public static void start() {
        Stage stage = new Stage();
        stage.setTitle("Player Picker");
        stage.setScene(new Scene(players));
        stage.show();
    }

}
