
package com.pluralsight;

public class Player {
    private String name;
    private Hand hand;

    public Player(String name) { //constructor initializes the player name and an empty hand.
        this.name = name;
        this.hand = new Hand();  // initialize the hand
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", hand=" + hand +
                '}';
    }
}

