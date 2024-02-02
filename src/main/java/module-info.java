module me.vehbi.gridgame {
    requires javafx.controls;
    requires javafx.fxml;


    opens me.vehbi.gridgame to javafx.fxml;
    exports me.vehbi.gridgame;
}