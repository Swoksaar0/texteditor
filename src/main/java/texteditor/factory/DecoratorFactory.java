package texteditor.factory;

import texteditor.decorator.BoldDecorator;
import texteditor.decorator.ItalicDecorator;
import texteditor.decorator.UnderlineDecorator;
import texteditor.strategy.PlainStrategy;
import texteditor.strategy.TextFormatStrategy;

public class DecoratorFactory extends FormatFactory {
    private final boolean bold;
    private final boolean italic;
    private final boolean underline;

    public DecoratorFactory(boolean bold, boolean italic, boolean underline) {
        this.bold = bold;
        this.italic = italic;
        this.underline = underline;
    }

    @Override
    public TextFormatStrategy createStrategy() {
        TextFormatStrategy strategy = new PlainStrategy();

        if (bold) {
            strategy = new BoldDecorator(strategy);
        }
        if (italic) {
            strategy = new ItalicDecorator(strategy);
        }
        if (underline) {
            strategy = new UnderlineDecorator(strategy);
        }

        return strategy;
    }
}