import java.io.File;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class AnyImageEncoderController {

    @FXML
    private ImageView imgCover;

    private Image cover = null;

    @FXML
    void btnOpenCover_onClick(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Cover Image");
        File file = fileChooser.showOpenDialog(getStage());
        if (file != null) {
            cover = new Image(file.toURI().toString());
            imgCover.setImage(cover);
            // YOUR CODE HERE: show the file's name and the image's size
        }
    }

    private Stage getStage() {
        return (Stage) imgCover.getScene().getWindow();
    }
}
