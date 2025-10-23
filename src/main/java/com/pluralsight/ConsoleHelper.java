package com.pluralsight;

import java.util.Scanner;

public class ConsoleHelper { //  Provides helper methods for prompting integers, strings, and choices.
    private static Scanner scanner = new Scanner(System.in);

    //This method asks the user to type a whole number integer and returns it
    public static int promptForInt(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(" Invalid number! Please try again.");
            }
        }
    }

    // Prompt for string input like player names
    public static String promptForString(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }

    // Prompt user for a choice input Y/N or H/S input
    public static String promptForChoice(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim().toUpperCase();
    }


}