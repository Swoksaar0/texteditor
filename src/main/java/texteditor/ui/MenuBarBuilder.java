package texteditor.ui;

import javafx.scene.control.*;

public class MenuBarBuilder {
    private final MenuBar menuBar;

    public MenuBarBuilder() {
        this.menuBar = new MenuBar();
    }

    public MenuBarBuilder addFileMenu(
            Runnable onNew,
            Runnable onOpen,
            Runnable onSave,
            Runnable onExit) {

        Menu fileMenu = new Menu("File");

        MenuItem newItem = new MenuItem("New");
        MenuItem openItem = new MenuItem("Open...");
        MenuItem saveItem = new MenuItem("Save...");
        MenuItem exitItem = new MenuItem("Exit");

        newItem.setOnAction(e -> onNew.run());
        openItem.setOnAction(e -> onOpen.run());
        saveItem.setOnAction(e -> onSave.run());
        exitItem.setOnAction(e -> onExit.run());

        fileMenu.getItems().addAll(newItem, openItem, saveItem, new SeparatorMenuItem(), exitItem);
        menuBar.getMenus().add(fileMenu);

        return this;
    }

    public MenuBarBuilder addEditMenu() {
        Menu editMenu = new Menu("Edit");

        MenuItem cutItem = new MenuItem("Cut");
        MenuItem copyItem = new MenuItem("Copy");
        MenuItem pasteItem = new MenuItem("Paste");

        editMenu.getItems().addAll(cutItem, copyItem, pasteItem);
        menuBar.getMenus().add(editMenu);

        return this;
    }

    public MenuBarBuilder addFormatMenu(Runnable onBold, Runnable onItalic, Runnable onUnderline) {
        Menu formatMenu = new Menu("Format");

        MenuItem boldItem = new MenuItem("Bold");
        MenuItem italicItem = new MenuItem("Italic");
        MenuItem underlineItem = new MenuItem("Underline");

        boldItem.setOnAction(e -> onBold.run());
        italicItem.setOnAction(e -> onItalic.run());
        underlineItem.setOnAction(e -> onUnderline.run());

        formatMenu.getItems().addAll(boldItem, italicItem, underlineItem);
        menuBar.getMenus().add(formatMenu);

        return this;
    }

    public MenuBarBuilder addHelpMenu(Runnable onAbout) {
        Menu helpMenu = new Menu("Help");

        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> onAbout.run());

        helpMenu.getItems().add(aboutItem);
        menuBar.getMenus().add(helpMenu);

        return this;
    }

    public MenuBar build() {
        return menuBar;
    }
}