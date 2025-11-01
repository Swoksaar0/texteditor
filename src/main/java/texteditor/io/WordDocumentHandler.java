package texteditor.io;

import org.apache.poi.xwpf.usermodel.*;
import texteditor.model.TextSegment;

import java.io.*;
import java.util.List;

public class WordDocumentHandler {

    public static void save(List<TextSegment> segments, File file) throws IOException {
        XWPFDocument document = new XWPFDocument();
        XWPFParagraph paragraph = document.createParagraph();

        for (TextSegment segment : segments) {
            XWPFRun run = paragraph.createRun();
            run.setText(segment.getText());

            if (segment.hasStyle("bold")) {
                run.setBold(true);
            }
            if (segment.hasStyle("italic")) {
                run.setItalic(true);
            }
            if (segment.hasStyle("underline")) {
                run.setUnderline(UnderlinePatterns.SINGLE);
            }
        }

        try (FileOutputStream out = new FileOutputStream(file)) {
            document.write(out);
        }
        document.close();
    }

    public static String open(File file) throws IOException {
        StringBuilder content = new StringBuilder();

        try (FileInputStream fis = new FileInputStream(file);
             XWPFDocument document = new XWPFDocument(fis)) {

            for (XWPFParagraph paragraph : document.getParagraphs()) {
                content.append(paragraph.getText()).append("\n");
            }
        }

        return content.toString();
    }
}
