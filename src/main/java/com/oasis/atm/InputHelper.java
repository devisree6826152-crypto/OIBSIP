package com.oasis.atm;

import java.io.Console;
import java.util.Scanner;

/**
 * Utility class to safely parse user console input via Scanner or System.console().
 * Prevents program crashes, handles InputMismatchException and non-numeric inputs,
 * supports masked PIN entry, and continuously prompts until valid input is received.
 */
public class InputHelper {

    /**
     * Reads a non-empty string input from the user.
     *
     * @param scanner Scanner instance.
     * @param prompt  Prompt message displayed to the user.
     * @return Validated non-empty trimmed string.
     */
    public static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            if (input != null && !input.trim().isEmpty()) {
                return input.trim();
            }
            System.out.println("  ✗ Invalid Input: Input cannot be empty. Please try again.\n");
        }
    }

    /**
     * Reads a PIN string from the user.
     * Uses System.console().readPassword() if available to mask PIN input; otherwise falls back gracefully to Scanner.
     *
     * @param scanner Scanner instance.
     * @param prompt  Prompt message displayed to the user.
     * @return Validated PIN string.
     */
    public static String readPin(Scanner scanner, String prompt) {
        Console console = System.console();
        while (true) {
            System.out.print(prompt);
            String pin;
            if (console != null) {
                char[] passwordChars = console.readPassword();
                pin = (passwordChars != null) ? new String(passwordChars) : "";
            } else {
                pin = scanner.nextLine();
            }

            if (pin != null && !pin.trim().isEmpty()) {
                return pin.trim();
            }
            System.out.println("  ✗ Invalid Input: PIN cannot be empty. Please try again.\n");
        }
    }

    /**
     * Reads an integer within a specified inclusive range [min, max].
     *
     * @param scanner Scanner instance.
     * @param prompt  Prompt message displayed to user.
     * @param min     Minimum allowed value.
     * @param max     Maximum allowed value.
     * @return Validated integer.
     */
    public static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                int value = Integer.parseInt(input.trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("  ✗ Invalid Menu Choice: Please enter a number between %d and %d.%n%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ✗ Invalid Input: Please enter a valid numeric option.\n");
            }
        }
    }

    /**
     * Reads a positive double monetary amount greater than a specified minimum threshold.
     *
     * @param scanner   Scanner instance.
     * @param prompt    Prompt message displayed to user.
     * @param minStrict Minimum strict boundary (e.g. 0.0 for > 0).
     * @return Validated positive double value.
     */
    public static double readDouble(Scanner scanner, String prompt, double minStrict) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                double value = Double.parseDouble(input.trim());
                if (value > minStrict) {
                    return value;
                }
                System.out.println("  ✗ Amount must be greater than zero.\n");
            } catch (NumberFormatException e) {
                System.out.println("  ✗ Invalid Input: Please enter a valid monetary amount (e.g. 1500 or 2500.50).\n");
            }
        }
    }

    /**
     * Asks a Yes/No confirmation question (Y/N).
     *
     * @param scanner Scanner instance.
     * @param prompt  Prompt question string.
     * @return true if user answered 'Y' or 'YES', false if 'N' or 'NO'.
     */
    public static boolean readConfirmation(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            if (input != null && !input.trim().isEmpty()) {
                String clean = input.trim().toUpperCase();
                if (clean.equals("Y") || clean.equals("YES")) {
                    return true;
                }
                if (clean.equals("N") || clean.equals("NO")) {
                    return false;
                }
            }
            System.out.println("  ✗ Invalid Input: Please enter 'Y' for Yes or 'N' for No.\n");
        }
    }
}
