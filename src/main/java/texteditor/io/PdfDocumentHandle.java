package texteditor.io;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Text;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import texteditor.model.TextSegment;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class PdfDocumentHandle {

    public static void save(List<TextSegment> segments, File file) throws IOException {
        PdfWriter writer = new PdfWriter(file);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        Paragraph paragraph = new Paragraph();

        for (TextSegment segment : segments) {
            Text text = new Text(segment.getText());

            if (segment.hasStyle("bold")) {
                text.setBold();
            }
            if (segment.hasStyle("italic")) {
                text.setItalic();
            }
            if (segment.hasStyle("underline")) {
                text.setUnderline();
            }

            paragraph.add(text);
        }

        document.add(paragraph);
        document.close();
    }

    public static String open(File file) throws IOException {
        try (PDDocument document = PDDocument.load(file)) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }
}