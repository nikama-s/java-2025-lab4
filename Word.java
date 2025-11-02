import java.util.ArrayList;
import java.util.List;

/**
 * Word is built from an array (List) of Letter objects.
 */
public class Word {
    private List<Letter> letters = new ArrayList<>();

    public Word(StringBuffer buffer) {
        for (int i = 0; i < buffer.length(); i++) {
            char c = buffer.charAt(i);
            if (Character.isLetter(c)) {
                letters.add(new Letter(c));
            }
        }
    }

    /** Removes all occurrences of the first letter (case-insensitive), except the first one. */
    public void processWord() {
        if (letters.isEmpty()) return;

        Letter first = letters.get(0);
        List<Letter> processed = new ArrayList<>();
        processed.add(first);

        for (int i = 1; i < letters.size(); i++) {
            Letter current = letters.get(i);
            if (!current.isSameIgnoreCase(first)) {
                processed.add(current);
            }
        }

        letters = processed;
    }

    public StringBuffer toBuffer() {
        StringBuffer result = new StringBuffer();
        for (Letter l : letters) {
            result.append(l.getCharacter());
        }
        return result;
    }

    @Override
    public String toString() {
        return toBuffer().toString();
    }
}
