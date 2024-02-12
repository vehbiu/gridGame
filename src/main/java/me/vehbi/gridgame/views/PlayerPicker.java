package me.vehbi.gridgame.views;

import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import me.vehbi.gridgame.Application;
import me.vehbi.gridgame.game.Player;

import javafx.scene.control.ListView;

public final class PlayerPicker extends Application {
    private static final ListView<Player> players = new ListView<>();
    private static Player selected;
    private static Text current = new Text("Current: " + (selected == null ? "" : selected.getName()));
    static {
//        current.setStyle("-fx-font-size: 20");
        current.setFont(Font.font("Verdana", FontWeight.BOLD, 20));
    }

    public static ObservableList<Player> getPlayers() {
        return players.getItems();
    }
    public static void addPlayer(Player player) {
        players.getItems().add(player);
    }
    public static void setCurrent(Player player) {
        selected = player;
        players.getSelectionModel().select(player);
        current.setText("Current: " + (selected == null ? "" : selected.getName()));
    }

    public static void next() {
        int i = players.getItems().indexOf(selected);
        if (i == players.getItems().size() - 1) {
            setCurrent(players.getItems().getFirst());
            return;
        }
        setCurrent(players.getItems().get(i + 1));
    }

    public static void start() {
        Stage stage = new Stage();
        stage.setTitle("Player Picker");
//        players.setDisable(true);
        VBox container = new VBox();
        container.getChildren().add(current);
        container.getChildren().add(players);

        stage.setScene(new Scene(container, 200, 200));

        stage.show();
    }


}
