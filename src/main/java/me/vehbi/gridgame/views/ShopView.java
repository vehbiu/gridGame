package me.vehbi.gridgame.views;

import javafx.event.Event;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;
import me.vehbi.gridgame.game.Player;
import me.vehbi.gridgame.game.items.Item;
import me.vehbi.gridgame.game.items.impl.Knife;
import me.vehbi.gridgame.game.items.impl.Obsidian;
import me.vehbi.gridgame.game.items.impl.Obstacle;
import me.vehbi.gridgame.game.items.impl.bomb.Bomb;
import me.vehbi.gridgame.game.items.impl.bomb.OBomb;
import me.vehbi.gridgame.util.NotifUtil;

public class ShopView {
    private static final ListView<Item> shopItems = new ListView<>() {{
        getItems().addAll(
                new Bomb(), new OBomb(), new Obstacle(), new Obsidian(), new Knife()
        );
    }};


    public static void start() {
        Stage stage = new Stage();
        stage.setOnCloseRequest(Event::consume);
        stage.setTitle("Game Shop");
        final VBox container = new VBox();
        container.setPadding(new Insets(10));
        container.setSpacing(10);
        container.getChildren().add(shopItems);

        final Text desc = new Text("Select an item to buy");
        container.getChildren().add(desc);
        shopItems.setOnMouseClicked(e -> {
            Item selected = shopItems.getSelectionModel().getSelectedItem();
            if (selected == null) return;
            desc.setText(selected.getDescription());
        });

        final Button buy = getBuyBtn();
        container.getChildren().add(buy);

        stage.setScene(new Scene(container, 200, 300));
        stage.setWidth(200);

        stage.setX(Screen.getPrimary().getVisualBounds().getMaxX() - (stage.getWidth() + 100));

        stage.show();
    }

    private static Button getBuyBtn() {
        final Button buy = new Button("Buy Now");

        buy.setOnMouseClicked(e -> {
            Item selected = shopItems.getSelectionModel().getSelectedItem();
//            selected = switch (selected.getName()) {
//                case "Bomb" -> new Bomb();
//                case "OtBomb" -> new OBomb();
//                case "Obstacle" -> new Obstacle();
//                case "Obsidian" -> new Obsidian();
//                default -> selected;
//            };
//            if (selected == null) return;
            Player player = PlayerPicker.getSelected();
            if (player.getScore() < selected.getPrice()) {
                NotifUtil.showError("You don't have enough money!");
                return;
            }
            player.setScore(player.getScore() - selected.getPrice());
            player.addItem(selected);
        });
        buy.setPrefWidth(200);
        return buy;
    }


}
