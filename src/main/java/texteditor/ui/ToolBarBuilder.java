package texteditor.ui;

import javafx.scene.control.*;
import texteditor.factory.*;
import texteditor.strategy.TextFormatStrategy;

import java.util.function.Consumer;

public class ToolBarBuilder {
    private final ToolBar toolBar;

    public ToolBarBuilder() {
        this.toolBar = new ToolBar();
    }

    public ToolBarBuilder addFileButtons(
            Runnable onNew,
            Runnable onOpen,
            Runnable onSave) {

        Button newBtn = new Button("New");
        Button openBtn = new Button("Open");
        Button saveBtn = new Button("Save");

        newBtn.setOnAction(e -> onNew.run());
        openBtn.setOnAction(e -> onOpen.run());
        saveBtn.setOnAction(e -> onSave.run());

        toolBar.getItems().addAll(newBtn, openBtn, saveBtn);
        return this;
    }

    public ToolBarBuilder addSeparator() {
        toolBar.getItems().add(new Separator());
        return this;
    }

    public ToolBarBuilder addFormatButtons(Consumer<TextFormatStrategy> onFormatChange) {
        Button plainBtn = new Button("Plain");
        Button boldBtn = new Button("B");
        Button italicBtn = new Button("I");
        Button underlineBtn = new Button("U");

        boldBtn.setStyle("-fx-font-weight: bold;");
        italicBtn.setStyle("-fx-font-style: italic;");
        underlineBtn.setStyle("-fx-text-decoration: underline;");

        plainBtn.setOnAction(e -> {
            FormatFactory factory = new PlainFactory();
            onFormatChange.accept(factory.getStrategy());
        });

        boldBtn.setOnAction(e -> {
            FormatFactory factory = new BoldFactory();
            onFormatChange.accept(factory.getStrategy());
        });

        italicBtn.setOnAction(e -> {
            FormatFactory factory = new ItalicFactory();
            onFormatChange.accept(factory.getStrategy());
        });

        underlineBtn.setOnAction(e -> {
            FormatFactory factory = new UnderlineFactory();
            onFormatChange.accept(factory.getStrategy());
        });

        toolBar.getItems().addAll(plainBtn, boldBtn, italicBtn, underlineBtn);
        return this;
    }

    public ToolBarBuilder addCombinedFormatControls(Consumer<TextFormatStrategy> onApply) {
        Label label = new Label(" Combine: ");
        ToggleButton boldToggle = new ToggleButton("B");
        ToggleButton italicToggle = new ToggleButton("I");
        ToggleButton underlineToggle = new ToggleButton("U");
        Button applyBtn = new Button("Apply");

        boldToggle.setStyle("-fx-font-weight: bold;");
        italicToggle.setStyle("-fx-font-style: italic;");
        underlineToggle.setStyle("-fx-text-decoration: underline;");

        applyBtn.setOnAction(e -> {
            FormatFactory factory = new DecoratorFactory(
                    boldToggle.isSelected(),
                    italicToggle.isSelected(),
                    underlineToggle.isSelected()
            );
            onApply.accept(factory.getStrategy());
        });

        toolBar.getItems().addAll(label, boldToggle, italicToggle, underlineToggle, applyBtn);
        return this;
    }

    public ToolBar build() {
        return toolBar;
    }
}