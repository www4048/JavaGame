import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Main - Game entry point class
 * Creates the game window and initializes the game
 */
public class Main {

    /**
     * Program entry point
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createAndShowGame();
        });
    }

    /**
     * Create and display the game window
     */
    private static void createAndShowGame() {
        JFrame frame = new JFrame("Submarine Hunter - Depth Charge Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        GamePanel gamePanel = new GamePanel();
        frame.add(gamePanel);
        frame.pack();

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        gamePanel.requestFocusInWindow();
    }
}