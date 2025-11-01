package texteditor.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class StatusBarBuilder {
    private final HBox statusBar;
    private Label statusLabel;
    private Label countLabel;

    public StatusBarBuilder() {
        this.statusBar = new HBox(20);
        this.statusBar.setPadding(new Insets(5, 10, 5, 10));
        this.statusBar.setStyle("-fx-background-color: #e0e0e0; -fx-border-color: #c0c0c0; -fx-border-width: 1 0 0 0;");
    }

    public StatusBarBuilder addStatusLabel() {
        this.statusLabel = new Label("Ready");
        statusBar.getChildren().add(statusLabel);
        return this;
    }

    public StatusBarBuilder addCountLabel() {
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        this.countLabel = new Label("Characters: 0 | Words: 0");
        statusBar.getChildren().addAll(spacer, countLabel);
        return this;
    }

    public Label getStatusLabel() {
        return statusLabel;
    }

    public Label getCountLabel() {
        return countLabel;
    }

    public HBox build() {
        return statusBar;
    }
}