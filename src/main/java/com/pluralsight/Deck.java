package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private List<Card> cards;

    public Deck() { //  Constructor builds a full 52-card deck.
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] values = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        cards = new ArrayList<>();

        for (String suit : suits) {   // loop through
            for (String value :values) {
                Card card = new Card(value, suit);
                cards.add(card);
            }
        }
    }

    public void shuffle() {  //  Randomly shuffle the deck.
        Collections.shuffle(cards);
    }

    public Card deal() {
        if (cards.size() > 0) {
            Card card = cards.remove(0);
            return card;
        } else {
            return null;  //Deals remove the top card from the deck.
        }
    }

    public int getSize() {
        return cards.size();

    }

    @Override
    public String toString() {
        return "Deck{" +
                "cards=" + cards +
                '}';
    }
}


