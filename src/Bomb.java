import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

/**
 * Bomb - Depth charge class
 * Dropped by the ship to destroy submarines
 */
public class Bomb {

    private int x;
    private int y;
    private int speed;
    private int width;
    private int height;
    private BufferedImage image;
    private boolean active;
    private static final int DEFAULT_SPEED = 4;
    private static final int DEFAULT_WIDTH = 10;
    private static final int DEFAULT_HEIGHT = 10;

    /**
     * Create a new bomb
     * @param x Initial x position (center)
     * @param y Initial y position
     */
    public Bomb(int x, int y) {
        this.active = true;
        this.speed = DEFAULT_SPEED;
        loadImage();
        this.x = x - width / 2;
        this.y = y;
    }

    /**
     * Load bomb image
     */
    private void loadImage() {
        image = ImageLoader.loadImage("boom");
        if (image != null) {
            width = image.getWidth();
            height = image.getHeight();
        } else {
            width = DEFAULT_WIDTH;
            height = DEFAULT_HEIGHT;
        }
    }

    /**
     * Update bomb position (sink down)
     */
    public void updatePosition() {
        y += speed;
    }

    /**
     * Check if bomb is out of screen bounds
     * @param screenHeight The height of the game screen
     * @return true if bomb has sunk below the screen
     */
    public boolean isOutOfBounds(int screenHeight) {
        return y > screenHeight;
    }

    /**
     * Draw the bomb on screen
     * @param g Graphics context
     */
    public void draw(Graphics g) {
        if (image != null && active) {
            g.drawImage(image, x, y, null);
        }
    }

    /**
     * Get the collision bounds of the bomb
     * @return Rectangle representing collision area
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    /**
     * Check collision with a submarine
     * @param submarine The submarine to check collision with
     * @return true if bomb collides with submarine
     */
    public boolean collidesWith(Submarine submarine) {
        return getBounds().intersects(submarine.getBounds());
    }

    /**
     * Mark bomb as inactive (exploded)
     */
    public void deactivate() {
        this.active = false;
    }

    public boolean isActive() {
        return active;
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

    /**
     * Get center X for explosion effect
     * @return Center X coordinate
     */
    public int getCenterX() {
        return x + width / 2;
    }

    /**
     * Get center Y for explosion effect
     * @return Center Y coordinate
     */
    public int getCenterY() {
        return y + height / 2;
    }
}