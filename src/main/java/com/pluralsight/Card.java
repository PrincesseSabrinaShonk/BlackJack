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
        return value;       // return (isFaceUp) / value : "#" ; does the same thing line 16-17
    }
// his job is to Returns a int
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

