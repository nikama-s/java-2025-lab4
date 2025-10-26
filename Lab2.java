/**
 * Lab Work No. 2
 * Topic: Strings in Java
 * Number in the group: 14
 *
 * C3 = 14 mod 3 = 2 → StringBuffer
 * C17 = 14 mod 17 = 14 → In each word of the given text, remove all subsequent occurrences of the first letter of this word.
 */

import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter text:");
            String inputText = scanner.nextLine();

            if (inputText == null || inputText.trim().isEmpty()) {
                throw new IllegalArgumentException("Text cannot be null or empty.");
            }

            StringBuffer textBuffer = new StringBuffer(inputText);

            StringBuffer result = processText(textBuffer);

            System.out.println("\nProcessed text:");
            System.out.println(result.toString());

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (NullPointerException e) {
            System.err.println("Null pointer error: " + e.getMessage());
        } catch (IndexOutOfBoundsException e) {
            System.err.println("Index error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }

    /**
     * Processes the given text.
     * For each word, removes all subsequent occurrences of its first character.
     * Preserves original text structure (spacing, punctuation, newlines).
     *
     * @param textBuffer input text as StringBuffer
     * @return processed text as StringBuffer
     */
    public static StringBuffer processText(StringBuffer textBuffer) {
        if (textBuffer == null || textBuffer.length() == 0) {
            throw new IllegalArgumentException("Text cannot be null or empty.");
        }

        StringBuffer result = new StringBuffer();
        StringBuffer currentWord = new StringBuffer();

        for (int i = 0; i < textBuffer.length(); i++) {
            char c = textBuffer.charAt(i);

            if (Character.isLetter(c)) {
                currentWord.append(c);
            } else {
                if (currentWord.length() > 0) {
                    result.append(processWord(currentWord));
                    currentWord.setLength(0);
                }
                result.append(c);
            }
        }

        if (currentWord.length() > 0) {
            result.append(processWord(currentWord));
        }

        return result;
    }

    /**
     * Removes all subsequent occurrences of the first character in a word (case-insensitive).
     *
     * @param word StringBuffer containing one word
     * @return processed word as StringBuffer
     */
    private static StringBuffer processWord(StringBuffer word) {
        if (word == null || word.length() == 0) {
            return new StringBuffer();
        }

        StringBuffer processed = new StringBuffer();
        char firstChar = word.charAt(0);
        char firstCharLower = Character.toLowerCase(firstChar);
        char firstCharUpper = Character.toUpperCase(firstChar);
        
        processed.append(firstChar);

        for (int i = 1; i < word.length(); i++) {
            char currentChar = word.charAt(i);
            if (currentChar != firstCharLower && currentChar != firstCharUpper) {
                processed.append(currentChar);
            }
        }

        return processed;
    }
}
