import java.awt.Graphics;
import java.awt.image.BufferedImage;

/**
 * Explosion - Visual explosion effect class
 * Displays animated explosion when a submarine is destroyed
 */
public class Explosion {

    private int x;
    private int y;
    private BufferedImage[] images;
    private int currentFrame;
    private int frameCounter;
    private boolean finished;
    private static final int FRAME_DELAY = 5;

    /**
     * Create a new explosion effect
     * @param centerX Center x position of explosion
     * @param centerY Center y position of explosion
     */
    public Explosion(int centerX, int centerY) {
        this.currentFrame = 0;
        this.frameCounter = 0;
        this.finished = false;
        loadImages();

        if (images[0] != null) {
            this.x = centerX - images[0].getWidth() / 2;
            this.y = centerY - images[0].getHeight() / 2;
        } else {
            this.x = centerX;
            this.y = centerY;
        }
    }

    /**
     * Load explosion animation images
     */
    private void loadImages() {
        images = new BufferedImage[3];
        images[0] = ImageLoader.loadImage("b");
        images[1] = ImageLoader.loadImage("b1");
        images[2] = ImageLoader.loadImage("b2");
    }

    /**
     * Update explosion animation
     */
    public void updateAnimation() {
        frameCounter++;
        if (frameCounter >= FRAME_DELAY) {
            frameCounter = 0;
            currentFrame++;
            if (currentFrame >= images.length) {
                finished = true;
            }
        }
    }

    /**
     * Draw the explosion on screen
     * @param g Graphics context
     */
    public void draw(Graphics g) {
        if (!finished && currentFrame < images.length && images[currentFrame] != null) {
            g.drawImage(images[currentFrame], x, y, null);
        }
    }

    /**
     * Check if explosion animation is finished
     * @return true if animation completed
     */
    public boolean isFinished() {
        return finished;
    }
}