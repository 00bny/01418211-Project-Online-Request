package ku.cs.services;

import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.ImagePattern;

import java.io.File;

public class CroppedImage {

    public ImagePattern showImage(String profilePicturePath) {

        File profilePictureFile = new File(profilePicturePath);
        Image originalImage = new Image(profilePictureFile.toURI().toString());

        double width = originalImage.getWidth();
        double height = originalImage.getHeight();

        double size = Math.min(width, height);

        double cropX = (width - size) / 2;
        double cropY = (height - size) / 2;

        PixelReader pixelReader = originalImage.getPixelReader();

        WritableImage croppedImage = new WritableImage(pixelReader,
                (int) Math.round(cropX),
                (int) Math.round(cropY),
                (int) Math.round(size),
                (int) Math.round(size));

        return new ImagePattern(croppedImage);
    }
}
