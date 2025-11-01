package texteditor.factory;

import texteditor.strategy.TextFormatStrategy;

public abstract class FormatFactory {
    public abstract TextFormatStrategy createStrategy();

    public TextFormatStrategy getStrategy() {
        TextFormatStrategy strategy = createStrategy();
        System.out.println("Created strategy: " + strategy.getFormatName());
        return strategy;
    }
}