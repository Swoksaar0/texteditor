package texteditor.model;

import java.util.ArrayList;
import java.util.List;

public class EditorDocument {
    private String content;
    private final List<TextSegment> segments;

    public EditorDocument() {
        this.content = "";
        this.segments = new ArrayList<>();
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<TextSegment> getSegments() {
        return new ArrayList<>(segments);
    }

    public void addSegment(TextSegment segment) {
        segments.add(segment);
    }

    public void clearSegments() {
        segments.clear();
    }

    public void clear() {
        content = "";
        segments.clear();
    }
}
