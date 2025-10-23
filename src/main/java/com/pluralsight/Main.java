package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

// Ask how many players
        int numPlayers = ConsoleHelper.promptForInt("How many player would like to play enter a number");

        // Create the player list and prompt for each player name
        List<Player> players = new ArrayList<>();
        for (int i = 0; i < numPlayers; i++) {
            String name = ConsoleHelper.promptForString("Enter player " + (i + 1) + " name");
            players.add(new Player(name));
        }

        // Create and shuffle the deck
        Deck deck = new Deck();
        deck.shuffle();

        // Deal 2 cards to each player
        for (Player player : players) {
            player.getHand().deal(deck.deal());
            player.getHand().deal(deck.deal());
        }

        //  Each player takes their turn Hit or Stay
        for (Player player : players) {
            while (true) {
                System.out.println("\n" + player.getName() + "'s hand: " + player.getHand());
                if (player.getHand().getValue() >= 21) break;   // Stop if player already has 21 or higher

                String choice = ConsoleHelper.promptForChoice("Hit or Stay? (H/S)");  // Ask player whether to Hit or Stay
                if (choice.equals("H")) {
                    player.getHand().deal(deck.deal());
                } else {
                    break;
                }
            }
        }

        // Determine the winner
        Player winner = null;
        int highest = 0;

        for (Player player : players) {
            int score = player.getHand().getValue();
            System.out.println(player.getName() + " final hand: " + player.getHand());
            if (score <= 21 && score > highest) {
                highest = score;
                winner = player;
            }
        }

        // Announce who win
        if (winner != null) {
            System.out.println("\n Winner: " + winner.getName() + " with " + highest + " points!");
        } else {
            System.out.println("\nNo winner");
        }
    }
}