package texteditor.factory;

import texteditor.strategy.PlainStrategy;
import texteditor.strategy.TextFormatStrategy;

public class PlainFactory extends FormatFactory {
    @Override
    public TextFormatStrategy createStrategy() {
        return new PlainStrategy();
    }
}