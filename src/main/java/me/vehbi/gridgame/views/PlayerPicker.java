package me.vehbi.gridgame.views;

import javafx.collections.ObservableList;
import javafx.event.Event;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;
import me.vehbi.gridgame.Application;
import me.vehbi.gridgame.game.OwnedItem;
import me.vehbi.gridgame.game.Player;

import javafx.scene.control.ListView;
import me.vehbi.gridgame.game.items.Item;

public final class PlayerPicker extends Application {
    private static final ListView<Player> players = new ListView<>();
    private static Player selected;
    private static final Text current = new Text("None Selected");
    private static final Text playerInfo = new Text("Player Info");
    private static final ListView<OwnedItem> playerItems = new ListView<>();

    static {
        current.setFont(Font.font("Verdana", FontWeight.BOLD, 20));
//        current.setStyle("-fx-margin: 30px");
    }

    public static OwnedItem getSelectedItem() {
        OwnedItem s = playerItems.getSelectionModel().getSelectedItem();
        return (s != null) ? s : selected.getItems().getFirst();
    }
    public static ObservableList<Player> getPlayers() {
        return players.getItems();
    }
    public static void addPlayer(Player player) {
        players.getItems().add(player);
    }

    public static Player getRandom() {
        return players.getItems().get((int) (Math.random() * players.getItems().size()));
    }

    public static void setCurrent(Player player) {
        selected = player;
        players.getSelectionModel().select(player);
        players.getFocusModel().focus(players.getItems().indexOf(player));
        if (selected == null) return;
        current.setText(selected.getName());
        current.setFill(selected.getColor());
        playerInfo.setText(String.format("Score: %d", selected.getScore()));
        playerItems.getItems().clear();
        playerItems.getItems().addAll(selected.getItems());
    }

    public static void reloadData() {
        if (playerItems.getItems().size() != selected.getItems().size()) {
            playerItems.getItems().clear();
            playerItems.getItems().addAll(selected.getItems());
        }
        playerItems.refresh();
        playerInfo.setText(String.format("Score: %d", selected.getScore()));
//        setCurrent(selected);
    }

    public static void next() {
        int i = players.getItems().indexOf(selected);
        if (i == players.getItems().size() - 1) {
            setCurrent(players.getItems().getFirst());
            return;
        }
        setCurrent(players.getItems().get(i + 1));
    }
    public static Player getSelected() {
        return selected;
    }

    public static void start() {
        Stage stage = new Stage();
        stage.setOnCloseRequest(Event::consume);
        stage.setTitle("Player Picker");

        final VBox container = new VBox();
        container.setPadding(new Insets(10));
        container.setSpacing(10);

        final VBox currentAndScore = new VBox();
        currentAndScore.getChildren().add(current);
        currentAndScore.getChildren().add(playerInfo);
        container.getChildren().add(currentAndScore);
        container.getChildren().add(players);
        container.getChildren().add(playerItems);

        /* Next Player Button */
        final Button next = new Button("Next Player");
        next.setPrefWidth(200);
        next.setOnAction(e -> next());
        container.getChildren().add(next);

        stage.setScene(new Scene(container, 200, 300));
        stage.setWidth(200);
        stage.setX(stage.getWidth() + 100);

        stage.show();
    }


}
