package com.pluralsight;

import java.util.ArrayList;

public class Hand {
    private ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void deal(Card card) {
        cards.add(card); // Add a new card to the player hand.
    }

    public int getSize() {
        return cards.size();
    }

    public int getValue() { // Calculates the total point value of the hand.
        int value = 0;
        for (Card card : cards) {
            value += card.getPointValue();  //
        }
        return value;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Card card : cards) {
            sb.append(card).append(", ");
        }
        if (sb.length() > 0) sb.setLength(sb.length() - 2); // Remove trailing comma
        sb.append(" (Value: ").append(getValue()).append(")");
        return sb.toString();
    }
}
