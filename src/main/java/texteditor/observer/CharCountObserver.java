package texteditor.observer;

import javafx.application.Platform;
import javafx.scene.control.Label;

public class CharCountObserver implements EditorObserver {
    private final Label countLabel;

    public CharCountObserver(Label countLabel) {
        this.countLabel = countLabel;
    }

    @Override
    public void onEditorEvent(EditorEvent event) {
        if (event.getType() == EventType.TEXT_CHANGED) {
            Platform.runLater(() -> {
                String text = event.getMessage();
                int charCount = text.length();
                int wordCount = text.trim().isEmpty() ? 0 : text.trim().split("\\s+").length;

                countLabel.setText("Characters: " + charCount + " | Words: " + wordCount);
            });
        }
    }
}