package texteditor.decorator;

import texteditor.strategy.TextFormatStrategy;

public class UnderlineDecorator extends FormatDecorator {

    public UnderlineDecorator(TextFormatStrategy strategy) {
        super(strategy);
    }
    @Override
    public String getCssStyle() {
        String baseStyle = wrappedStrategy.getCssStyle();
        return baseStyle + (baseStyle.isEmpty() ? "" : " ") + "-fx-underline: true;";
    }
    @Override
    public String getFormatName() {
        String baseName = wrappedStrategy.getFormatName();
        return baseName.equals("Plain") ? "Underline" : baseName + "+Underline";
    }
}