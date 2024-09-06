package ku.cs.controllers;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import ku.cs.services.FXRouter;

import java.io.IOException;

public class AboutUsController {

    @FXML
    private ImageView KULogoView;

    @FXML
    private ImageView HanaView;

    @FXML
    private ImageView BenView;

    @FXML
    private ImageView AomsinView;

    @FXML
    private ImageView MamilkView;

    @FXML
    public void initialize() {
        Image logo = new Image(getClass().getResource("/images/ku-white-logo.png").toString());
        Image hana = new Image(getClass().getResource("/images/hana.jpg").toString());
        Image ben = new Image(getClass().getResource("/images/ben.jpg").toString());
        Image aomsin = new Image(getClass().getResource("/images/aomsin.jpg").toString());
        Image mamilk = new Image(getClass().getResource("/images/mamilk.jpg").toString());
        KULogoView.setImage(logo);
        HanaView.setImage(hana);
        BenView.setImage(ben);
        AomsinView.setImage(aomsin);
        MamilkView.setImage(mamilk);
    }

    @FXML
    public void onBackButtonClick() {
        try {
            FXRouter.goTo("setting");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
