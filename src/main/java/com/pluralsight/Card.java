package com.pluralsight;

public class Card {
    private String suit;
    private String value;

    public Card(String value, String suit) {
        this.value = value;
        this.suit = suit;
    }

    public String getSuit() {
        return suit;
    }

    public String getValue() {
        return value;
    }
//  Returns the Blackjack point value of the card
    public int getPointValue() {
        switch (value) {
            case "A": return 11;
            case "K":
            case "Q":
            case "J": return 10;
            default:
                try {
                    return Integer.parseInt(value);
                } catch (NumberFormatException e) {
                    return 0;
                }
        }
    }

    @Override
    public String toString() {
        return value + " of " + suit;
    }

}

