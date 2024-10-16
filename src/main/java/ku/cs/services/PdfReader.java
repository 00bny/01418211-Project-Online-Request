package ku.cs.services;

import javafx.scene.Scene;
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

public class PdfReader {

    public void showPdf(String pdfFilePath, int width, int height) throws IOException {
        PDDocument document = PDDocument.load(new File(pdfFilePath));
        PDFRenderer pdfRenderer = new PDFRenderer(document);

        BufferedImage bufferedImage = pdfRenderer.renderImageWithDPI(0, 150, ImageType.RGB);
        File tempFile = new File("data/request-pdf/showPdf.png");
        ImageIO.write(bufferedImage, "png", tempFile);

        Image fxImage = new Image(tempFile.toURI().toString());

        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("ใบคำร้อง");

        ImageView imageView = new ImageView(fxImage);
        imageView.setFitWidth(width);
        imageView.setPreserveRatio(true);

        VBox popupRoot = new VBox(imageView);
        Scene popupScene = new Scene(popupRoot, width, height);

        popupStage.setScene(popupScene);
        popupStage.show();

        document.close();

    }
}
