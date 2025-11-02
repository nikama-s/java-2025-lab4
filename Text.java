import java.util.ArrayList;
import java.util.List;

/**
 * Represents a text consisting of multiple sentences.
 */
public class Text {
    private List<Sentence> sentences = new ArrayList<>();

    public Text(StringBuffer input) {
        StringBuffer normalized = normalizeSpaces(input);
        splitIntoSentences(normalized);
    }

    private StringBuffer normalizeSpaces(StringBuffer input) {
        StringBuffer result = new StringBuffer();
        boolean lastWasWhitespace = false;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == ' ' || c == '\t') {
                if (!lastWasWhitespace) {
                    result.append(' ');
                    lastWasWhitespace = true;
                }
            } else {
                result.append(c);
                lastWasWhitespace = false;
            }
        }
        return result;
    }

    private void splitIntoSentences(StringBuffer normalized) {
        int start = 0;

        for (int i = 0; i < normalized.length(); i++) {
            char c = normalized.charAt(i);
            if (c == '.' || c == '!' || c == '?') {
                if (i >= start) {
                    StringBuffer sentenceBuffer = new StringBuffer();
                    for (int j = start; j <= i; j++) {
                        sentenceBuffer.append(normalized.charAt(j));
                    }
                    if (hasNonWhitespace(sentenceBuffer)) {
                        sentences.add(new Sentence(sentenceBuffer));
                    }
                }
                start = i + 1;
            }
        }

        if (start < normalized.length()) {
            StringBuffer sentenceBuffer = new StringBuffer();
            for (int j = start; j < normalized.length(); j++) {
                sentenceBuffer.append(normalized.charAt(j));
            }
            if (hasNonWhitespace(sentenceBuffer)) {
                sentences.add(new Sentence(sentenceBuffer));
            }
        }
    }

    private boolean hasNonWhitespace(StringBuffer buffer) {
        for (int i = 0; i < buffer.length(); i++) {
            if (!Character.isWhitespace(buffer.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    /** Process all sentences in the text. */
    public void processText() {
        for (Sentence s : sentences) {
            s.processSentence();
        }
    }

    public StringBuffer toBuffer() {
        StringBuffer result = new StringBuffer();
        for (Sentence s : sentences) {
            result.append(s.toBuffer());
        }
        return result;
    }

    @Override
    public String toString() {
        return toBuffer().toString().trim();
    }
}
