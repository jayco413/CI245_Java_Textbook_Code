import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;

public class AnyImageEncoder {

    // 1 means +1, 0 means neutral, 2 means -1
    public static int symbolOf(int value) {
        return (value + 1) % 3;
    }

    // The value from 0 to 255 nearest to value
    // that carries the given symbol
    public static int roundToSymbol(int value, int symbol) {
        // YOUR CODE HERE
        return 0;
    }

    // Three components per pixel
    public static long capacity(Image image) {
        return (long) (image.getWidth() * image.getHeight() * 3);
    }

    public static WritableImage encode(Image cover, String message) {
        // YOUR CODE HERE
        return null;
    }

    public static String decode(Image image) {
        // YOUR CODE HERE
        return null;
    }
}
