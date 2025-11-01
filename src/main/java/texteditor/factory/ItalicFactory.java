package texteditor.factory;

import texteditor.strategy.ItalicStrategy;
import texteditor.strategy.TextFormatStrategy;

public class ItalicFactory extends FormatFactory {
    @Override
    public TextFormatStrategy createStrategy() {
        return new ItalicStrategy();
    }
}