package ku.cs.controllers.general;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.control.ScrollPane;
import ku.cs.models.PassData;
import ku.cs.services.FXRouter;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public class UserManualController {
    @FXML private VBox pdfPagesContainer;
    @FXML private ScrollPane pdfScrollPane;

    @FXML private ImageView KULogoView;
    private PassData passData;
    private UUID userUuid;

    private PDDocument document;
    private PDFRenderer renderer;
    private int currentPageIndex = 0;

    @FXML
    public void initialize() {
        File logoFile = new File("data/image/ku-white-logo.png");
        Image logo = new Image(logoFile.toURI().toString());
        KULogoView.setImage(logo);

        passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();

        File pdfFile = new File("data/manual/คู่มือการใช้งานระบบจัดการคำร้อง (KURM) โดยกลุ่ม bham-am.pdf");
        loadPdfFile(pdfFile);
        loadNextPages();
        setupScrollListener();
    }

    // Load PDF file and set up renderer
    private void loadPdfFile(File pdfFile) {
        try {
            document = PDDocument.load(pdfFile);
            renderer = new PDFRenderer(document);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // In loadNextPages method, increase the width
    private void loadNextPages() {
        for (int i = currentPageIndex; i < currentPageIndex + 1 && i < document.getNumberOfPages(); i++) {
            Image pdfImage = renderPdfPageAsImage(i);
            if (pdfImage != null) {
                ImageView imageView = new ImageView(pdfImage);
                imageView.setPreserveRatio(true);
                imageView.setFitWidth(800); // Increase width for larger display
                pdfPagesContainer.getChildren().add(imageView);
            }
        }
        currentPageIndex += 1;
    }

    // In renderPdfPageAsImage method, increase DPI for higher resolution
    private Image renderPdfPageAsImage(int pageIndex) {
        try {
            Path tempFile = Files.createTempFile("pdf_page_" + pageIndex, ".png");
            Files.deleteIfExists(tempFile);
            javax.imageio.ImageIO.write(renderer.renderImageWithDPI(pageIndex, 200), "png", tempFile.toFile()); // Use higher DPI
            return new Image(tempFile.toUri().toString());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Set up scroll listener to load more pages as the user scrolls down
    private void setupScrollListener() {
        pdfScrollPane.vvalueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.doubleValue() == 1.0) {
                loadNextPages();
            }
        });
    }

    @FXML
    public void onBackButtonClick() {
        try {
            if (passData != null) {
                if (passData.getData() != null && passData.getSecondData() != null) {
                    FXRouter.back(new PassData(userUuid, passData.getData(), passData.getSecondData()));
                } else if (passData.getData() != null) {
                    FXRouter.back(new PassData(userUuid, passData.getData()));
                } else {
                    FXRouter.back(new PassData(userUuid));
                }
            } else {
                FXRouter.back(new PassData(userUuid));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
