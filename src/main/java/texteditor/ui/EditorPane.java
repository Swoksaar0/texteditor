package texteditor.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import org.fxmisc.richtext.StyleClassedTextArea;

public class EditorPane {
    private final BorderPane pane;
    private final StyleClassedTextArea textArea;
    private final Label titleLabel;

    public EditorPane() {
        this.pane = new BorderPane();
        this.titleLabel = new Label("Editor");
        this.textArea = new StyleClassedTextArea();

        setupUI();
    }

    private void setupUI() {
        textArea.setWrapText(true);
        textArea.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 14px;");

        VBox container = new VBox(5);
        container.setPadding(new Insets(10));
        container.getChildren().addAll(titleLabel, textArea);
        VBox.setVgrow(textArea, Priority.ALWAYS);

        pane.setCenter(container);
    }

    public StyleClassedTextArea getTextArea() {
        return textArea;
    }

    public BorderPane getPane() {
        return pane;
    }

    public void setTitle(String title) {
        titleLabel.setText(title);
    }
}