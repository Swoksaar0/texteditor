package texteditor.factory;

import texteditor.strategy.BoldStrategy;
import texteditor.strategy.TextFormatStrategy;

public class BoldFactory extends FormatFactory {
    @Override
    public TextFormatStrategy createStrategy() {
        return new BoldStrategy();
    }
}