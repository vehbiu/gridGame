package me.vehbi.gridgame.views;

import javafx.event.Event;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;
import me.vehbi.gridgame.game.OwnedItem;
import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;
import me.vehbi.gridgame.game.items.impl.ExplodingItem;
import me.vehbi.gridgame.game.items.impl.Normal;

import java.util.ArrayList;

public class ShopView {
    private static final ListView<Item> shopItems = new ListView<>() {{
        getItems().addAll(new ExplodingItem(), new Normal());
    }};

    public static void start() {
        Stage stage = new Stage();
        stage.setOnCloseRequest(Event::consume);
        stage.setTitle("Game Shop");
        final VBox container = new VBox();
        container.setPadding(new Insets(10));
        container.setSpacing(10);
        container.getChildren().add(shopItems);

        final Button buy = new Button("Buy Now");

        buy.setOnMouseClicked(e -> {
            Item selected = shopItems.getSelectionModel().getSelectedItem();
            if (selected == null) return;
            if (PlayerPicker.getSelected().getScore() < selected.getPrice()) {
                return;
            }
            PlayerPicker.getSelected().setScore(PlayerPicker.getSelected().getScore() - selected.getPrice());
            ArrayList<OwnedItem> ownedItems = PlayerPicker.getSelected().getItems();
            for (OwnedItem ownedItem : ownedItems) {
                if (ownedItem.getItem().equals(selected)) {
                    ownedItem.add(1);
                    break;
                }
            }
            PlayerPicker.getSelected().getItems().add(new OwnedItem(selected, 1));
        });
        buy.setPrefWidth(200);
        container.getChildren().add(buy);

        stage.setScene(new Scene(container, 200, 300));
        stage.setWidth(200);

        System.out.println(stage.getWidth());
        stage.setX(Screen.getPrimary().getVisualBounds().getMaxX() - (stage.getWidth() + 100));

        stage.show();
    }


}
