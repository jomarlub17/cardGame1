package com.cardgames.cardgame;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class CardPane extends Pane {
    private ImageView imageView;

    public CardPane(Card card) {
        imageView = new ImageView();
        imageView.setFitWidth(100);
        imageView.setFitHeight(140);
        getChildren().add(imageView);
        setCard(card);
    }

    public void setCard(Card card) {
        String path = "/com/png/" + card.getImage();
        Image image = new Image(getClass().getResourceAsStream(path));
        imageView.setImage(image);

    }

}
