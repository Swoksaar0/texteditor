package texteditor.strategy;

public class UnderlineStrategy implements TextFormatStrategy {
    @Override
    public String getCssStyle() {
        return "-fx-underline: true;";
    }
    @Override
    public String getFormatName() {
        return "Underline";
    }
}