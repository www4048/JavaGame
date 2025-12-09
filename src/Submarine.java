import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.Random;

/**
 * Submarine - Enemy submarine class
 * Submarines appear randomly from left or right side and move across the screen
 */
public class Submarine {

    private int x;
    private int y;
    private int speed;
    private int width;
    private int height;
    private BufferedImage image;
    private boolean movingRight;
    private boolean alive;
    private int score;

    private static final String[] SUBMARINE_IMAGES = {"q1", "q2", "r1", "h2"};
    private static final int[] SUBMARINE_SCORES = {10, 20, 30, 50};
    private static final Random random = new Random();
    private static final int DEFAULT_WIDTH = 30;
    private static final int DEFAULT_HEIGHT = 20;
    private static final int MIN_SPEED = 1;
    private static final int SPEED_RANGE = 3;

    /**
     * Create a new submarine
     * @param screenWidth The width of the game screen
     * @param seaTopY The y coordinate of the sea surface
     * @param seaBottomY The y coordinate of the sea bottom
     */
    public Submarine(int screenWidth, int seaTopY, int seaBottomY) {
        this.alive = true;

        int imageIndex = random.nextInt(SUBMARINE_IMAGES.length);
        this.image = ImageLoader.loadImage(SUBMARINE_IMAGES[imageIndex]);
        this.score = SUBMARINE_SCORES[imageIndex];

        if (image != null) {
            width = image.getWidth();
            height = image.getHeight();
        } else {
            width = DEFAULT_WIDTH;
            height = DEFAULT_HEIGHT;
        }

        this.speed = MIN_SPEED + random.nextInt(SPEED_RANGE);
        this.movingRight = random.nextBoolean();

        if (movingRight) {
            this.x = -width;
        } else {
            this.x = screenWidth;
        }

        int availableHeight = seaBottomY - seaTopY - height;
        if (availableHeight > 0) {
            this.y = seaTopY + random.nextInt(availableHeight);
        } else {
            this.y = seaTopY;
        }
    }

    /**
     * Update submarine position
     */
    public void updatePosition() {
        if (movingRight) {
            x += speed;
        } else {
            x -= speed;
        }
    }

    /**
     * Check if submarine is out of screen bounds
     * @param screenWidth The width of the game screen
     * @return true if submarine has left the screen
     */
    public boolean isOutOfBounds(int screenWidth) {
        if (movingRight) {
            return x > screenWidth;
        } else {
            return x + width < 0;
        }
    }

    /**
     * Draw the submarine on screen
     * @param g Graphics context
     */
    public void draw(Graphics g) {
        if (image != null && alive) {
            g.drawImage(image, x, y, null);
        }
    }

    /**
     * Get the collision bounds of the submarine
     * @return Rectangle representing collision area
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    /**
     * Mark submarine as destroyed
     */
    public void destroy() {
        this.alive = false;
    }

    public boolean isAlive() {
        return alive;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getScore() {
        return score;
    }

    /**
     * Get the center X position for explosion effect
     * @return Center X coordinate
     */
    public int getCenterX() {
        return x + width / 2;
    }

    /**
     * Get the center Y position for explosion effect
     * @return Center Y coordinate
     */
    public int getCenterY() {
        return y + height / 2;
    }
}