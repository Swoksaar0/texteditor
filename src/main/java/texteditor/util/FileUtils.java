package texteditor.util;

import java.io.File;

public class FileUtils {

    public static String getFileExtension(File file) {
        String name = file.getName();
        int lastDot = name.lastIndexOf('.');
        return lastDot > 0 ? name.substring(lastDot + 1).toLowerCase() : "";
    }

    public static String getFileName(File file) {
        String name = file.getName();
        int lastDot = name.lastIndexOf('.');
        return lastDot > 0 ? name.substring(0, lastDot) : name;
    }

    public static boolean isWordDocument(File file) {
        return getFileExtension(file).equals("docx");
    }

    public static boolean isPdfDocument(File file) {
        return getFileExtension(file).equals("pdf");
    }

    public static boolean isTextDocument(File file) {
        return getFileExtension(file).equals("txt");
    }
}