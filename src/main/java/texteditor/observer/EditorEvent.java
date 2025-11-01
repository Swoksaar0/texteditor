package texteditor.observer;

public class EditorEvent {
    private final EventType type;
    private final String message;
    private final long timestamp;

    public EditorEvent(EventType type, String message) {
        this.type = type;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }

    public EventType getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public long getTimestamp() {
        return timestamp;
    }
}