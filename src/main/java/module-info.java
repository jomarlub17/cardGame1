module com.cardgames.cardgame {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.cardgames.cardgame to javafx.fxml;
    exports com.cardgames.cardgame;
}