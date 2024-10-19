package ku.cs.controllers.general;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import ku.cs.models.PassData;
import ku.cs.services.FXRouter;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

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

    private PassData passData;
    private UUID userUuid;

    @FXML
    public void initialize() {
        passData = (PassData) FXRouter.getData();
        userUuid = passData.getUserUuid();

        File logoFile = new File("data/image/ku-white-logo.png");
        Image logo = new Image(logoFile.toURI().toString());

        File hanaFile = new File("data/image/hana.jpg");
        Image hana = new Image(hanaFile.toURI().toString());

        File benFile = new File("data/image/ben.jpg");
        Image ben = new Image(benFile.toURI().toString());

        File aomsinFile = new File("data/image/aomsin.jpg");
        Image aomsin =  new Image(aomsinFile.toURI().toString());

        File mamilkFile = new File("data/image/mamilk.jpg");
        Image mamilk  =  new Image(mamilkFile.toURI().toString());

        KULogoView.setImage(logo);
        HanaView.setImage(hana);
        BenView.setImage(ben);
        AomsinView.setImage(aomsin);
        MamilkView.setImage(mamilk);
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
