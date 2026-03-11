package com.cardgames.cardgame;

import java.util.ArrayList;
import java.util.Collections;

public class DeckOfCards {
    private ArrayList<Card> deck = new ArrayList<>();

    private String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "jack", "queen", "king", "ace"};
    private String[] suits = {"clubs", "spades", "hearts", "diamonds"};

    public DeckOfCards() {
        buildDeck();
    }

    private void buildDeck() {
        deck.clear();
        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(new Card(rank, suit));
            }
        }
        Collections.shuffle(deck);
    }

    public Card[] dealFour() {
        buildDeck();
        Card[] hand = new Card[4];
        for (int i = 0; i < 4; i++) {
            hand[i] = deck.remove(0);
        }
        return hand;
    }
}
