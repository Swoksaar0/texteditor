package texteditor.factory;

import texteditor.strategy.UnderlineStrategy;
import texteditor.strategy.TextFormatStrategy;

public class UnderlineFactory extends FormatFactory {
    @Override
    public TextFormatStrategy createStrategy() {
        return new UnderlineStrategy();
    }
}