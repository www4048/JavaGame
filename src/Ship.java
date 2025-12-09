import java.awt.Graphics;
import java.awt.image.BufferedImage;

/**
 * Ship - The player-controlled warship class
 * The ship floats on the sea surface and can move left/right to drop depth charges
 */
public class Ship {

    private int x;
    private int y;
    private int speed;
    private int width;
    private int height;
    private BufferedImage[] images;
    private int currentImageIndex;
    private int animationCounter;
    private static final int ANIMATION_DELAY = 10;
    private static final int DEFAULT_SPEED = 5;

    /**
     * Create a new ship
     * @param x Initial x position
     * @param y Initial y position (sea surface level)
     */
    public Ship(int x, int y) {
        this.x = x;
        this.y = y;
        this.speed = DEFAULT_SPEED;
        this.currentImageIndex = 0;
        this.animationCounter = 0;
        loadImages();
    }

    /**
     * Load ship images for animation
     */
    private void loadImages() {
        images = new BufferedImage[2];
        images[0] = ImageLoader.loadImage("ship0");
        images[1] = ImageLoader.loadImage("ship1");
        if (images[0] != null) {
            width = images[0].getWidth();
            height = images[0].getHeight();
        }
    }

    /**
     * Move the ship to the left
     * @param leftBound The left boundary of the game area
     */
    public void moveLeft(int leftBound) {
        if (x - speed >= leftBound) {
            x -= speed;
        }
    }

    /**
     * Move the ship to the right
     * @param rightBound The right boundary of the game area
     */
    public void moveRight(int rightBound) {
        if (x + width + speed <= rightBound) {
            x += speed;
        }
    }

    /**
     * Update animation state
     */
    public void updateAnimation() {
        animationCounter++;
        if (animationCounter >= ANIMATION_DELAY) {
            animationCounter = 0;
            currentImageIndex = (currentImageIndex + 1) % images.length;
        }
    }

    /**
     * Draw the ship on screen
     * @param g Graphics context
     */
    public void draw(Graphics g) {
        if (images[currentImageIndex] != null) {
            g.drawImage(images[currentImageIndex], x, y, null);
        }
    }

    /**
     * Create a bomb at the ship's position
     * @return A new Bomb object dropped from the ship
     */
    public Bomb dropBomb() {
        int bombX = x + width / 2;
        int bombY = y + height;
        return new Bomb(bombX, bombY);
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
}