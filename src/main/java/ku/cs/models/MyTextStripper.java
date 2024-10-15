package ku.cs.models;

import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.TextPosition;

import java.io.IOException;
import java.util.List;

public class MyTextStripper extends PDFTextStripper {

    private String searchText;

    // Constructor to accept the text to search for
    public MyTextStripper(String searchText) throws IOException {
        super();
        this.searchText = searchText;
    }

    @Override
    protected void writeString(String string, List<TextPosition> textPositions) throws IOException {
        StringBuilder extractedText = new StringBuilder();

        // Iterate through all the text positions and concatenate the characters
        for (TextPosition text : textPositions) {
            extractedText.append(text.getUnicode());
        }

        String combinedText = extractedText.toString();

        // Check if the combined text contains the search text
        if (combinedText.contains(searchText)) {
            System.out.println("Found text: '" + searchText + "'");
            for (TextPosition text : textPositions) {
                System.out.println("Character: " + text.getUnicode() + " at x: " + text.getXDirAdj() + ", y: " + text.getYDirAdj());
            }
        }

        // Continue with default behavior
        super.writeString(string, textPositions);
    }
}
