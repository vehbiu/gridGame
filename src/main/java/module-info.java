module me.vehbi.gridgame {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;



    opens me.vehbi.gridgame to javafx.fxml;
    exports me.vehbi.gridgame;
    exports me.vehbi.gridgame.game;
    exports me.vehbi.gridgame.game.items;
}