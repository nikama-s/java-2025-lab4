import java.util.ArrayList;
import java.util.List;

/**
 * Represents a sentence consisting of words and punctuation marks.
 */
public class Sentence {
    private List<Object> elements = new ArrayList<>(); // Word or PunctuationMark

    public Sentence(StringBuffer buffer) {
        StringBuffer temp = new StringBuffer();

        for (int i = 0; i < buffer.length(); i++) {
            char c = buffer.charAt(i);
            if (Character.isLetter(c)) {
                temp.append(c);
            } else {
                if (temp.length() > 0) {
                    StringBuffer wordBuffer = new StringBuffer(temp);
                    elements.add(new Word(wordBuffer));
                    temp.setLength(0);
                }
                elements.add(new PunctuationMark(c));
            }
        }

        if (temp.length() > 0) {
            StringBuffer wordBuffer = new StringBuffer(temp);
            elements.add(new Word(wordBuffer));
        }
    }

    /** Processes all words in the sentence. */
    public void processSentence() {
        for (Object el : elements) {
            if (el instanceof Word) {
                ((Word) el).processWord();
            }
        }
    }

    public StringBuffer toBuffer() {
        StringBuffer sb = new StringBuffer();
        for (Object el : elements) {
            if (el instanceof Word) {
                sb.append(((Word) el).toBuffer());
            } else if (el instanceof PunctuationMark) {
                sb.append(((PunctuationMark) el).toBuffer());
            }
        }
        return sb;
    }

    @Override
    public String toString() {
        return toBuffer().toString();
    }
}
