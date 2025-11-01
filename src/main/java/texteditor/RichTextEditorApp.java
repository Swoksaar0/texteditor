package texteditor;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.fxmisc.richtext.StyleClassedTextArea;
import org.fxmisc.richtext.model.StyleSpans;
import org.fxmisc.richtext.model.StyleSpansBuilder;
import texteditor.factory.*;
import texteditor.io.DocumentHandler;
import texteditor.model.EditorDocument;
import texteditor.model.TextSegment;
import texteditor.observer.*;
import texteditor.strategy.TextFormatStrategy;
import texteditor.ui.*;
import texteditor.util.AlertHelper;

import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class RichTextEditorApp extends Application {

    private EditorDocument document;
    private StyleClassedTextArea textArea;
    private Label statusLabel;
    private Label countLabel;

    private TextFormatStrategy currentStrategy;
    private List<EditorObserver> observers;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Rich Text Editor - With Visual Formatting");




        BorderPane root = new BorderPane();

        String css = getClass().getResource("/styles/editor.css") != null
                ? getClass().getResource("/styles/editor.css").toExternalForm()
                : createInlineCSS();

        MenuBar menuBar = new MenuBarBuilder()
                .addFileMenu(
                        () -> newDocument(primaryStage),
                        () -> openDocument(primaryStage),
                        () -> saveDocument(primaryStage),
                        () -> exitApplication(primaryStage)
                )
                .addEditMenu()
                .addFormatMenu(
                        this::applyBold,
                        this::applyItalic,
                        this::applyUnderline
                )
                .addHelpMenu(this::showAbout)
                .build();

        root.setTop(menuBar);

        ToolBar toolBar = new ToolBarBuilder()
                .addFileButtons(
                        () -> newDocument(primaryStage),
                        () -> openDocument(primaryStage),
                        () -> saveDocument(primaryStage)
                )
                .addSeparator()
                .addFormatButtons(this::applyFormat)
                .addSeparator()
                .addCombinedFormatControls(this::applyFormat)
                .build();

        EditorPane editorPane = new EditorPane();
        textArea = editorPane.getTextArea();

        textArea.getStylesheets().add("data:text/css," + createInlineCSS());

        textArea.textProperty().addListener((obs, oldText, newText) -> {
            document.setContent(newText);
            notifyObservers(new EditorEvent(EventType.TEXT_CHANGED, newText));
        });

        StatusBarBuilder statusBarBuilder = new StatusBarBuilder();
        statusBarBuilder.addStatusLabel().addCountLabel();
        statusLabel = statusBarBuilder.getStatusLabel();
        countLabel = statusBarBuilder.getCountLabel();

        registerObservers();

        BorderPane centerPane = new BorderPane();
        centerPane.setTop(toolBar);
        centerPane.setCenter(editorPane.getPane());

        root.setCenter(centerPane);
        root.setBottom(statusBarBuilder.build());

        Scene scene = new Scene(root, 1200, 700);
        primaryStage.setScene(scene);
        primaryStage.setOnCloseRequest(e -> {
            e.consume();
            exitApplication(primaryStage);
        });

        primaryStage.show();

        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("Rich Text Editor Started - WITH VISUAL FORMATTING!");
        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("Design Patterns Implemented:");
        System.out.println("1. Strategy Pattern - Text formatting");
        System.out.println("2. Observer Pattern - Event notifications");
        System.out.println("3. Decorator Pattern - Combined formatting");
        System.out.println("4. Factory Method - Strategy creation");
        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("✨ NOW WITH REAL-TIME VISUAL FORMATTING! ✨");
        System.out.println("═══════════════════════════════════════════════════");
    }

    private String createInlineCSS() {
        return ".bold { -fx-font-weight: bold; } " +
                ".italic { -fx-font-style: italic; } " +
                ".underline { -fx-underline: true; } " +
                ".bold.italic { -fx-font-weight: bold; -fx-font-style: italic; } " +
                ".bold.underline { -fx-font-weight: bold; -fx-underline: true; } " +
                ".italic.underline { -fx-font-style: italic; -fx-underline: true; } " +
                ".bold.italic.underline { -fx-font-weight: bold; -fx-font-style: italic; -fx-underline: true; }";
    }

    private void registerObservers() {
        observers = List.of(
                new StatusBarObserver(statusLabel),
                new CharCountObserver(countLabel),
                new AutoSaveObserver()
        );
    }

    private void notifyObservers(EditorEvent event) {
        for (EditorObserver observer : observers) {
            observer.onEditorEvent(event);
        }
    }

    private void applyFormat(TextFormatStrategy strategy) {
        this.currentStrategy = strategy;

        int start = textArea.getSelection().getStart();
        int end = textArea.getSelection().getEnd();

        if (start == end) {
            AlertHelper.showInfo("No Selection", "Please select text to apply formatting.");
            return;
        }

        String selectedText = textArea.getSelectedText();

        // Determine which styles to apply
        String formatName = strategy.getFormatName();
        Collection<String> styles = parseFormatName(formatName);

        // Apply styles using RichTextFX
        textArea.setStyle(start, end, styles);

        // Save to document model
        TextSegment segment = new TextSegment(selectedText, start, end);
        for (String style : styles) {
            segment.addStyle(style);
        }
        document.addSegment(segment);

        notifyObservers(new EditorEvent(EventType.FORMAT_CHANGED, strategy.getFormatName()));

        statusLabel.setText("Applied " + formatName + " formatting");
    }

    private Collection<String> parseFormatName(String formatName) {
        java.util.Set<String> styles = new java.util.HashSet<>();

        if (formatName.contains("Bold")) {
            styles.add("bold");
        }
        if (formatName.contains("Italic")) {
            styles.add("italic");
        }
        if (formatName.contains("Underline")) {
            styles.add("underline");
        }

        return styles.isEmpty() ? Collections.emptyList() : styles;
    }

    private void applyBold() {
        FormatFactory factory = new BoldFactory();
        applyFormat(factory.getStrategy());
    }

    private void applyItalic() {
        FormatFactory factory = new ItalicFactory();
        applyFormat(factory.getStrategy());
    }

    private void applyUnderline() {
        FormatFactory factory = new UnderlineFactory();
        applyFormat(factory.getStrategy());
    }

    private void newDocument(Stage stage) {
        boolean confirm = AlertHelper.showConfirm(
                "New Document",
                "Create new document? Unsaved changes will be lost."
        );

        if (confirm) {
            textArea.clear();
            document.clear();
            notifyObservers(new EditorEvent(EventType.TEXT_CHANGED, ""));
            statusLabel.setText("New document created");
        }
    }

    private void openDocument(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Document");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("All Supported", "*.docx", "*.pdf", "*.txt"),
                new FileChooser.ExtensionFilter("Word Documents", "*.docx"),
                new FileChooser.ExtensionFilter("PDF Files", "*.pdf"),
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );

        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            try {
                String content = DocumentHandler.open(file);
                textArea.clear();
                textArea.appendText(content);
                document.setContent(content);

                notifyObservers(new EditorEvent(EventType.DOCUMENT_OPENED, file.getName()));
                AlertHelper.showInfo("Success", "Document opened successfully!");
            } catch (Exception e) {
                AlertHelper.showError("Error", "Failed to open file:\n" + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void saveDocument(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Document");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Word Documents", "*.docx"),
                new FileChooser.ExtensionFilter("PDF Files", "*.pdf"),
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );

        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            try {
                List<TextSegment> segments = document.getSegments();


                if (segments.isEmpty()) {
                    String text = document.getContent();
                    if (!text.isEmpty()) {
                        TextSegment segment = new TextSegment(text, 0, text.length());
                        segments.add(segment);
                    }
                }

                DocumentHandler.save(segments, file);

                notifyObservers(new EditorEvent(EventType.DOCUMENT_SAVED, file.getName()));
                AlertHelper.showInfo("Success", "Document saved successfully to:\n" + file.getName());
            } catch (Exception e) {
                AlertHelper.showError("Error", "Failed to save file:\n" + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void exitApplication(Stage stage) {
        boolean confirm = AlertHelper.showConfirm(
                "Exit",
                "Are you sure you want to exit?\nUnsaved changes will be lost."
        );

        if (confirm) {
            Platform.exit();
        }
    }

    private void showAbout() {
        AlertHelper.showInfo(
                "About Rich Text Editor",
                "Rich Text Editor v2.0\n" +
                        "WITH REAL-TIME VISUAL FORMATTING!\n\n" +
                        "Design Patterns Implemented:\n" +
                        "• Strategy Pattern - Text formatting strategies\n" +
                        "• Observer Pattern - Event notification system\n" +
                        "• Decorator Pattern - Combined text styling\n" +
                        "• Factory Method - Strategy object creation\n\n" +
                        "Features:\n" +
                        "• ✨ LIVE visual formatting (Bold, Italic, Underline)\n" +
                        "• Multiple format combinations\n" +
                        "• Export to Word (.docx) and PDF\n" +
                        "• Import from Word, PDF, and Text files\n" +
                        "• Character and word counting\n" +
                        "• Auto-save notifications\n\n" +
                        "Built with JavaFX + RichTextFX"
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}

