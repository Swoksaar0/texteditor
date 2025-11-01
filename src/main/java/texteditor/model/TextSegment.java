package texteditor.model;

import java.util.HashSet;
import java.util.Set;

public class TextSegment {
    private String text;
    private final Set<String> styles;
    private int startIndex;
    private int endIndex;

    public TextSegment(String text, int startIndex, int endIndex) {
        this.text = text;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.styles = new HashSet<>();
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Set<String> getStyles() {
        return new HashSet<>(styles);
    }

    public void addStyle(String style) {
        styles.add(style);
    }

    public void removeStyle(String style) {
        styles.remove(style);
    }

    public boolean hasStyle(String style) {
        return styles.contains(style);
    }

    public void toggleStyle(String style) {
        if (hasStyle(style)) {
            removeStyle(style);
        } else {
            addStyle(style);
        }
    }

    public int getStartIndex() {
        return startIndex;
    }

    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    public int getEndIndex() {
        return endIndex;
    }

    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }

    @Override
    public String toString() {
        return "TextSegment{" +
                "text='" + text + '\'' +
                ", styles=" + styles +
                ", range=[" + startIndex + "," + endIndex + "]" +
                '}';
    }
}