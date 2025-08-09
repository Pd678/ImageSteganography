import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class Steganography {

    public static void hideMessage(String imagePath, String outputPath, String message) throws Exception {
        BufferedImage img = ImageIO.read(new File(imagePath));
        int msgLen = message.length();
        message += "\0"; // End marker

        int width = img.getWidth();
        int height = img.getHeight();

        int charIndex = 0;
        outerLoop:
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = img.getRGB(x, y);
                if (charIndex < message.length()) {
                    char c = message.charAt(charIndex++);
                    rgb = (rgb & 0xFFFFFF00) | (c & 0xFF); // store char in last byte
                    img.setRGB(x, y, rgb);
                } else {
                    break outerLoop;
                }
            }
        }
        ImageIO.write(img, "png", new File(outputPath));
    }

    public static String extractMessage(String imagePath) throws Exception {
        BufferedImage img = ImageIO.read(new File(imagePath));
        StringBuilder sb = new StringBuilder();

        int width = img.getWidth();
        int height = img.getHeight();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = img.getRGB(x, y);
                char c = (char) (rgb & 0xFF);
                if (c == '\0') {
                    return sb.toString();
                }
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
