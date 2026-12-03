import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;

public class WhiteImageEncoder {
    public static final double PHI = (1 + Math.sqrt(5)) / 2;
    public static final int PLUS = 255;
    public static final int NEUTRAL = 254;
    public static final int MINUS = 253;

    public static String removeNonAscii(String text) {
        // YOUR CODE HERE
        return null;
    }

    public static int encodedValue(int ascii) {
        // YOUR CODE HERE
        return 0;
    }

    public static int decodedValue(int encoded) {
        // YOUR CODE HERE
        return 0;
    }

    // Each character's run, plus one NEUTRAL to close it
    public static int componentsNeeded(String message) {
        // YOUR CODE HERE
        return 0;
    }

    public static int imageWidth(int components) {
        // YOUR CODE HERE
        return 0;
    }

    public static int imageHeight(int width) {
        // YOUR CODE HERE
        return 0;
    }

    // The message as PLUS, MINUS and NEUTRAL values,
    // padded with NEUTRAL to length
    public static int[] toComponents(String message, int length) {
        // YOUR CODE HERE
        return null;
    }

    // Stops at a NEUTRAL with no run in front of it
    public static String fromComponents(int[] components) {
        // YOUR CODE HERE
        return null;
    }

    public static WritableImage toImage(int[] components,
                                        int width, int height) {
        // YOUR CODE HERE
        return null;
    }

    public static int[] readComponents(Image image) {
        // YOUR CODE HERE
        return null;
    }

    public static WritableImage encode(String message) {
        int width = imageWidth(componentsNeeded(message));
        int height = imageHeight(width);
        return toImage(toComponents(message, width * height * 3),
            width, height);
    }

    public static String decode(Image image) {
        return fromComponents(readComponents(image));
    }
}
