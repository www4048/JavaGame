import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * GamePanel - Main game panel class
 * Handles game rendering, logic, collision detection and user input
 */
public class GamePanel extends JPanel implements ActionListener, KeyListener {

    private static final int GAME_WIDTH = 800;
    private static final int GAME_HEIGHT = 600;
    private static final int SEA_TOP_Y = 150;
    private static final int GAME_DELAY = 16;
    private static final int SUBMARINE_SPAWN_DELAY = 100;
    private static final int MAX_SUBMARINES = 8;
    private static final int BOMB_COOLDOWN = 15;
    private static final int SHIP_WIDTH_OFFSET = 20;
    private static final int SHIP_HEIGHT_OFFSET = -85;
    private static final int SUBMARINE_SPAWN_DEPTH_OFFSET = 150;

    private BufferedImage backgroundImage;
    private Ship ship;
    private List<Submarine> submarines;
    private List<Bomb> bombs;
    private List<Explosion> explosions;
    private Timer gameTimer;
    private Random random;

    private int score;
    private int submarinesDestroyed;
    private int submarineSpawnCounter;
    private int bombCooldownCounter;

    private boolean leftPressed;
    private boolean rightPressed;
    private boolean spacePressed;
    private boolean gameRunning;

    /**
     * Create a new game panel
     */
    public GamePanel() {
        setPreferredSize(new Dimension(GAME_WIDTH, GAME_HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        initializeGame();
    }

    /**
     * Initialize game state and objects
     */
    private void initializeGame() {
        backgroundImage = ImageLoader.loadImage("background");
        random = new Random();
        submarines = new ArrayList<>();
        bombs = new ArrayList<>();
        explosions = new ArrayList<>();

        int shipStartX = GAME_WIDTH / 2 - SHIP_WIDTH_OFFSET;
        int shipStartY = SEA_TOP_Y - SHIP_HEIGHT_OFFSET;
        ship = new Ship(shipStartX, shipStartY);

        score = 0;
        submarinesDestroyed = 0;
        submarineSpawnCounter = 0;
        bombCooldownCounter = 0;

        leftPressed = false;
        rightPressed = false;
        spacePressed = false;
        gameRunning = true;

        gameTimer = new Timer(GAME_DELAY, this);
        gameTimer.start();
    }

    /**
     * Main game loop - called by timer
     * @param e Action event from timer
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            handleInput();
            updateGameObjects();
            checkCollisions();
            spawnSubmarines();
            removeDeadObjects();
        }
        repaint();
    }

    /**
     * Handle keyboard input for ship movement and bombing
     */
    private void handleInput() {
        if (leftPressed) {
            ship.moveLeft(0);
        }
        if (rightPressed) {
            ship.moveRight(GAME_WIDTH);
        }

        bombCooldownCounter--;
        if (spacePressed && bombCooldownCounter <= 0) {
            bombs.add(ship.dropBomb());
            bombCooldownCounter = BOMB_COOLDOWN;
        }
    }

    /**
     * Update all game objects
     */
    private void updateGameObjects() {
        ship.updateAnimation();

        for (Submarine submarine : submarines) {
            submarine.updatePosition();
        }

        for (Bomb bomb : bombs) {
            bomb.updatePosition();
        }

        for (Explosion explosion : explosions) {
            explosion.updateAnimation();
        }
    }

    /**
     * Check collisions between bombs and submarines
     */
    private void checkCollisions() {
        for (Bomb bomb : bombs) {
            if (!bomb.isActive()) {
                continue;
            }

            for (Submarine submarine : submarines) {
                if (!submarine.isAlive()) {
                    continue;
                }

                if (bomb.collidesWith(submarine)) {
                    bomb.deactivate();
                    submarine.destroy();
                    score += submarine.getScore();
                    submarinesDestroyed++;
                    explosions.add(new Explosion(submarine.getCenterX(), submarine.getCenterY()));
                    break;
                }
            }
        }
    }

    /**
     * Spawn new submarines randomly
     */
    private void spawnSubmarines() {
        submarineSpawnCounter++;
        if (submarineSpawnCounter >= SUBMARINE_SPAWN_DELAY && submarines.size() < MAX_SUBMARINES) {
            submarineSpawnCounter = 0;
            submarines.add(new Submarine(GAME_WIDTH, SEA_TOP_Y + SUBMARINE_SPAWN_DEPTH_OFFSET, GAME_HEIGHT));
        }
    }

    /**
     * Remove dead objects and objects that are out of bounds
     */
    private void removeDeadObjects() {
        Iterator<Submarine> subIterator = submarines.iterator();
        while (subIterator.hasNext()) {
            Submarine submarine = subIterator.next();
            if (!submarine.isAlive() || submarine.isOutOfBounds(GAME_WIDTH)) {
                subIterator.remove();
            }
        }

        Iterator<Bomb> bombIterator = bombs.iterator();
        while (bombIterator.hasNext()) {
            Bomb bomb = bombIterator.next();
            if (!bomb.isActive() || bomb.isOutOfBounds(GAME_HEIGHT)) {
                bombIterator.remove();
            }
        }

        Iterator<Explosion> explosionIterator = explosions.iterator();
        while (explosionIterator.hasNext()) {
            Explosion explosion = explosionIterator.next();
            if (explosion.isFinished()) {
                explosionIterator.remove();
            }
        }
    }

    /**
     * Render game graphics
     * @param g Graphics context
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawBackground(g);
        drawSubmarines(g);
        drawBombs(g);
        drawExplosions(g);
        drawShip(g);
        drawScore(g);
        drawInstructions(g);
    }

    /**
     * Draw scaled background image
     * @param g Graphics context
     */
    private void drawBackground(Graphics g) {
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, GAME_WIDTH, GAME_HEIGHT, null);
        } else {
            g.setColor(new Color(135, 206, 235));
            g.fillRect(0, 0, GAME_WIDTH, SEA_TOP_Y);
            g.setColor(new Color(0, 100, 200));
            g.fillRect(0, SEA_TOP_Y, GAME_WIDTH, GAME_HEIGHT - SEA_TOP_Y);
        }
    }

    /**
     * Draw all submarines
     * @param g Graphics context
     */
    private void drawSubmarines(Graphics g) {
        for (Submarine submarine : submarines) {
            submarine.draw(g);
        }
    }

    /**
     * Draw all bombs
     * @param g Graphics context
     */
    private void drawBombs(Graphics g) {
        for (Bomb bomb : bombs) {
            bomb.draw(g);
        }
    }

    /**
     * Draw all explosions
     * @param g Graphics context
     */
    private void drawExplosions(Graphics g) {
        for (Explosion explosion : explosions) {
            explosion.draw(g);
        }
    }

    /**
     * Draw the player ship
     * @param g Graphics context
     */
    private void drawShip(Graphics g) {
        ship.draw(g);
    }

    /**
     * Draw score display
     * @param g Graphics context
     */
    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Destroyed: " + submarinesDestroyed, 20, 55);
    }

    /**
     * Draw game instructions
     * @param g Graphics context
     */
    private void drawInstructions(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 14));
        g.drawString("Arrow Keys: Move | Space: Drop Bomb", GAME_WIDTH - 280, 30);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_LEFT || keyCode == KeyEvent.VK_A) {
            leftPressed = true;
        }
        if (keyCode == KeyEvent.VK_RIGHT || keyCode == KeyEvent.VK_D) {
            rightPressed = true;
        }
        if (keyCode == KeyEvent.VK_SPACE) {
            spacePressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (keyCode == KeyEvent.VK_LEFT || keyCode == KeyEvent.VK_A) {
            leftPressed = false;
        }
        if (keyCode == KeyEvent.VK_RIGHT || keyCode == KeyEvent.VK_D) {
            rightPressed = false;
        }
        if (keyCode == KeyEvent.VK_SPACE) {
            spacePressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}