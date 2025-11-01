package texteditor.util;

public class StyleUtils {

    public static String combineStyles(String... styles) {
        StringBuilder combined = new StringBuilder();
        for (String style : styles) {
            if (style != null && !style.isEmpty()) {
                combined.append(style).append(" ");
            }
        }
        return combined.toString().trim();
    }

    public static String getStyleForFormat(String format) {
        switch (format.toLowerCase()) {
            case "bold":
                return "-fx-font-weight: bold;";
            case "italic":
                return "-fx-font-style: italic;";
            case "underline":
                return "-fx-underline: true;";
            default:
                return "";
        }
    }
}
