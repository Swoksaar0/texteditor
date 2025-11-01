package texteditor.strategy;

public class PlainStrategy implements TextFormatStrategy {
    @Override
    public String getCssStyle() {
        return "";
    }

    @Override
    public String getFormatName() {
        return "Plain";
    }
}