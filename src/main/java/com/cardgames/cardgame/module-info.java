module com.cardgames.cardgame {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.cardgames.cardgame to javafx.fxml, javafx.graphics;
    exports com.cardgames.cardgame;
}