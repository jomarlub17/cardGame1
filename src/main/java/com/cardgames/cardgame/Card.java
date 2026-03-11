package com.cardgames.cardgame;

public class Card {
    private String rank;
    private String suit;

    public Card(String rank, String suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public String getRank() {
        return rank;
    }

    public String getSuit() {
        return suit;
    }

    public String getImage() {
        return rank + "_of_" + suit + ".png";
    }

    public int getValue() {
        return switch (rank) {
            case "ace" -> 1;
            case "jack" -> 11;
            case "queen" -> 12;
            case "king" -> 13;
            default -> Integer.parseInt(rank);
        };
    }
}
