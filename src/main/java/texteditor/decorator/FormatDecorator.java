package texteditor.decorator;

import texteditor.strategy.TextFormatStrategy;

public abstract class FormatDecorator implements TextFormatStrategy {
    protected TextFormatStrategy wrappedStrategy;

    public FormatDecorator(TextFormatStrategy strategy) {
        this.wrappedStrategy = strategy;
    }
    @Override
    public String getCssStyle() {
        return wrappedStrategy.getCssStyle();
    }
    @Override
    public String getFormatName() {
        return wrappedStrategy.getFormatName();
    }
}