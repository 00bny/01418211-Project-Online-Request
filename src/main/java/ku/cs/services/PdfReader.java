package ku.cs.services;

import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PdfReader {

    public void showPdf(String pdfFilePath, int width, int height) throws IOException {
        PDDocument document = PDDocument.load(new File(pdfFilePath));
        PDFRenderer pdfRenderer = new PDFRenderer(document);

        List<ImageView> imageViews = new ArrayList<>();

        // Loop through each page in the PDF and render as images
        for (int page = 0; page < document.getNumberOfPages(); page++) {
            BufferedImage bufferedImage = pdfRenderer.renderImageWithDPI(page, 150, ImageType.RGB);
            File tempFile = new File("data/request-pdf/showPdf_page_" + page + ".png");
            ImageIO.write(bufferedImage, "png", tempFile);

            Image fxImage = new Image(tempFile.toURI().toString());
            ImageView imageView = new ImageView(fxImage);
            imageView.setFitWidth(width);
            imageView.setPreserveRatio(true);

            imageViews.add(imageView);
        }

        // Create a VBox to hold all ImageViews
        VBox vBox = new VBox();
        vBox.getChildren().addAll(imageViews);

        // Add a ScrollPane to allow scrolling through multiple pages
        ScrollPane scrollPane = new ScrollPane(vBox);
        scrollPane.setFitToWidth(true);

        // Create and show a new stage for the PDF
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("PDF Viewer");

        Scene popupScene = new Scene(scrollPane, width, height);
        popupStage.setScene(popupScene);
        popupStage.show();

        // Close the document after rendering
        document.close();
    }
}