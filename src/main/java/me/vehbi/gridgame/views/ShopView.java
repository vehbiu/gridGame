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
import me.vehbi.gridgame.util.NotifUtil;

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

        final Button buy = getBuyBtn();
        container.getChildren().add(buy);

        stage.setScene(new Scene(container, 200, 300));
        stage.setWidth(200);

        System.out.println(stage.getWidth());
        stage.setX(Screen.getPrimary().getVisualBounds().getMaxX() - (stage.getWidth() + 100));

        stage.show();
    }

    private static Button getBuyBtn() {
        final Button buy = new Button("Buy Now");

        buy.setOnMouseClicked(e -> {
            Item selected = shopItems.getSelectionModel().getSelectedItem();
            if (selected == null) return;
            Player player = PlayerPicker.getSelected();
            if (player.getScore() < selected.getPrice()) {
                NotifUtil.showError("You don't have enough money!");
                return;
            }
            player.setScore(player.getScore() - selected.getPrice());
            ArrayList<OwnedItem> ownedItems = player.getItems();
            for (OwnedItem ownedItem : ownedItems) {
                if (ownedItem.getItem().equals(selected)) {
                    ownedItem.add(1);
                    PlayerPicker.reloadData();
                    break;
                }
            }
            player.getItems().add(new OwnedItem(selected, 1));
            PlayerPicker.reloadData();
        });
        buy.setPrefWidth(200);
        return buy;
    }


}
