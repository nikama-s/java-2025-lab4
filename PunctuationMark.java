/**
 * Represents a punctuation mark in a sentence.
 */
public class PunctuationMark {
    private char mark;

    public PunctuationMark(char mark) {
        this.mark = mark;
    }

    public char getMark() {
        return mark;
    }

    public StringBuffer toBuffer() {
        return new StringBuffer().append(mark);
    }

    @Override
    public String toString() {
        return String.valueOf(mark);
    }
}
