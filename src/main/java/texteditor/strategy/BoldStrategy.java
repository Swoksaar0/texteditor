package texteditor.strategy;

public class BoldStrategy implements TextFormatStrategy {
    @Override
    public String getCssStyle() {
        return "-fx-font-weight: bold;";
    }

    @Override
    public String getFormatName() {
        return "Bold";
    }
}