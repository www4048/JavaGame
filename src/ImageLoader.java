import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * ImageLoader - Image loading utility class
 * Responsible for loading game images from the pictures folder
 */
public class ImageLoader {

    private static final String IMAGE_PATH = "pictures/";

    /**
     * Load an image from the pictures folder
     * @param imageName The name of the image file (without extension)
     * @return The loaded BufferedImage, or null if loading fails
     */
    public static BufferedImage loadImage(String imageName) {
        try {
            return ImageIO.read(new File(IMAGE_PATH + imageName + ".png"));
        } catch (IOException e) {
            System.err.println("Failed to load image: " + imageName);
            e.printStackTrace();
            return null;
        }
    }
}