package texteditor.strategy;

public class ItalicStrategy implements TextFormatStrategy {
    @Override
    public String getCssStyle() {
        return "-fx-font-style: italic;";
    }

    @Override
    public String getFormatName() {
        return "Italic";
    }
}