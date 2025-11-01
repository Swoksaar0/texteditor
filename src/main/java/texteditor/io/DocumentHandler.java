package texteditor.io;

import texteditor.model.TextSegment;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class DocumentHandler {

    public static void save(List<TextSegment> segments, File file) throws IOException {
        String extension = getFileExtension(file);

        switch (extension.toLowerCase()) {
            case "docx":
                WordDocumentHandler.save(segments, file);
                break;
            case "pdf":
                PdfDocumentHandle.save(segments, file);
                break;
            case "txt":
            default:
                TextFileHandler.save(segments, file);
                break;
        }
    }

    public static String open(File file) throws IOException {
        String extension = getFileExtension(file);

        switch (extension.toLowerCase()) {
            case "docx":
                return WordDocumentHandler.open(file);
            case "pdf":
                return PdfDocumentHandle.open(file);
            case "txt":
            default:
                return TextFileHandler.open(file);
        }
    }

    private static String getFileExtension(File file) {
        String name = file.getName();
        int lastDot = name.lastIndexOf('.');
        return lastDot > 0 ? name.substring(lastDot + 1) : "";
    }
}
