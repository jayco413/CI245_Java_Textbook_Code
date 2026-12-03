import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class PixelReadDemo extends Application {

    @Override
    public void start(Stage stage) {
        WritableImage image = new WritableImage(2, 2);
        image.getPixelWriter().setColor(0, 0, Color.rgb(254, 254, 254));

        int x = 0;
        int y = 0;

        PixelReader reader = image.getPixelReader();
        Color c = reader.getColor(x, y);
        System.out.println(c);
        Platform.exit();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
