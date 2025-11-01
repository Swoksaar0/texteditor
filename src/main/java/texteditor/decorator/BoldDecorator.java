    package texteditor.decorator;

    import texteditor.strategy.TextFormatStrategy;

    public class BoldDecorator extends FormatDecorator {
        public BoldDecorator(TextFormatStrategy strategy) {
            super(strategy);
        }
        @Override
        public String getCssStyle() {
            String baseStyle = wrappedStrategy.getCssStyle();
            return baseStyle + (baseStyle.isEmpty() ? "" : " ") + "-fx-font-weight: bold;";
        }
        @Override
        public String getFormatName() {
            String baseName = wrappedStrategy.getFormatName();
            return baseName.equals("Plain") ? "Bold" : baseName + "+Bold";
        }
    }