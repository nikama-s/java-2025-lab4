/**
 * Lab Work No. 4
 * C3 = 14 mod 3 = 2 → StringBuffer
 * C17 = 14 mod 17 = 14 → In each word of the given text, remove all subsequent occurrences of the first letter of this word.
 */

import java.util.Scanner;

/**
 * Main class executing Lab 4.
 * Demonstrates relationships between classes and uses StringBuffer for text processing.
 */
public class Lab4Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter text:");
            String input = scanner.nextLine();

            if (input == null || input.trim().isEmpty()) {
                throw new IllegalArgumentException("Text cannot be null or empty.");
            }

            StringBuffer buffer = new StringBuffer(input);
            Text text = new Text(buffer);
            text.processText();

            System.out.println("\nProcessed text:");
            System.out.println(text.toBuffer().toString());
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
}

