import java.io.File;
import java.io.IOException;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.stage.Stage;
import javax.imageio.ImageIO;

public class MessageEncoderController {
    private final ExtensionFilter pngFiles =
        new ExtensionFilter("PNG Images (*.png)", "*.png");

    @FXML
    private Label lblStatus;
    @FXML
    private TextArea txtMessage;

    @FXML
    void btnEncode_onClick(ActionEvent event) {
        String message =
            WhiteImageEncoder.removeNonAscii(txtMessage.getText());
        // YOUR CODE HERE: report the components and the image size
        WritableImage image = WhiteImageEncoder.encode(message);

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Image");
        fileChooser.getExtensionFilters().add(pngFiles);
        File file = fileChooser.showSaveDialog(getStage());
        if (file != null) {
            try {
                ImageIO.write(SwingFXUtils.fromFXImage(image, null),
                    "png", file);
            } catch (IOException ex) {
                lblStatus.setText("Could not save " + file.getName());
            }
        }
    }

    @FXML
    void btnDecode_onClick(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Image");
        fileChooser.getExtensionFilters().add(pngFiles);
        File file = fileChooser.showOpenDialog(getStage());
        if (file != null) {
            Image image = new Image(file.toURI().toString());
            // YOUR CODE HERE: decode it and show the message
        }
    }

    private Stage getStage() {
        return (Stage) txtMessage.getScene().getWindow();
    }
}
