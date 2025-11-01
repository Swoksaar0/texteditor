    package texteditor.observer;

    import javafx.application.Platform;
    import javafx.scene.control.Label;
    import java.text.SimpleDateFormat;
    import java.util.Date;

    public class StatusBarObserver implements EditorObserver {
        private final Label statusLabel;
        private final SimpleDateFormat dateFormat;

        public StatusBarObserver(Label statusLabel) {
            this.statusLabel = statusLabel;
            this.dateFormat = new SimpleDateFormat("HH:mm:ss");
        }

        @Override
        public void onEditorEvent(EditorEvent event) {
            Platform.runLater(() -> {
                String time = dateFormat.format(new Date(event.getTimestamp()));
                String message = "";

                switch (event.getType()) {
                    case TEXT_CHANGED:
                        message = "Text modified";
                        break;
                    case FORMAT_CHANGED:
                        message = "Format: " + event.getMessage();
                        break;
                    case DOCUMENT_SAVED:
                        message = "Document saved";
                        break;
                    case DOCUMENT_OPENED:
                        message = "Document opened";
                        break;
                    case SELECTION_CHANGED:
                        message = "Selection changed";
                        break;
                }

                statusLabel.setText(message + " [" + time + "]");
            });
        }
    }