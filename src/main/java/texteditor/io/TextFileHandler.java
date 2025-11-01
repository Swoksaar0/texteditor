package texteditor.io;

import texteditor.model.TextSegment;

import java.io.*;
import java.util.List;

public class TextFileHandler {

    public static void save(List<TextSegment> segments, File file) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (TextSegment segment : segments) {
                writer.write(segment.getText());
            }
        }
    }

    public static String open(File file) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        return content.toString();
    }
}