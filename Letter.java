/**
 * Represents a single letter in the text.
 */
public class Letter {
    private char character;

    public Letter(char character) {
        this.character = character;
    }

    public char getCharacter() {
        return character;
    }

    public void setCharacter(char character) {
        this.character = character;
    }

    public boolean isSameIgnoreCase(Letter other) {
        return Character.toLowerCase(this.character) == Character.toLowerCase(other.character);
    }

    @Override
    public String toString() {
        return String.valueOf(character);
    }
}
