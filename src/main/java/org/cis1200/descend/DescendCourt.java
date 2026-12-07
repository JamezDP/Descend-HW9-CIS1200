package org.cis1200.descend;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * GameCourt
 * <p>
 * This class holds the primary game logic for how different objects interact
 * with one another. Take time to understand how the timer interacts with the
 * different methods and how it repaints the GUI on every tick().
 */
public class DescendCourt extends JPanel {

    // the state of the game logic
//    private Circle snitch; // the Golden Snitch, bounces

    private DescendModel model;

    private final JLabel status; // Current status text, i.e. "Running..."

    // Game constants
    public static final int COURT_WIDTH = DescendModel.COLS * DescendModel.TILE_SIZE;
    public static final int COURT_HEIGHT = DescendModel.ROWS * DescendModel.TILE_SIZE;
    public static final int SQUARE_VELOCITY = 4;

    // Update interval for timer, in milliseconds
    public static final int INTERVAL = 35;

    //tile colors
    public static final Color STAIRS_COLOR = new Color(100, 60, 12);
    public static final Color SAVE_COLOR = new Color(230, 200, 100);
    private static Color FLOOR_COLOR;
    private static Color WALL_COLOR;

    private boolean rightHeld = false;
    private boolean leftHeld = false;
    private boolean upHeld = false;
    private boolean downHeld = false;

    public DescendCourt(JLabel status) {
        // creates border around the court area, JComponent method
        setBorder(BorderFactory.createLineBorder(Color.BLACK));

        // The timer is an object which triggers an action periodically with the
        // given INTERVAL. We register an ActionListener with this timer, whose
        // actionPerformed() method is called each time the timer triggers. We
        // define a helper method called tick() that actually does everything
        // that should be done in a single time step.
        Timer timer = new Timer(INTERVAL, e -> tick());
        timer.start(); // MAKE SURE TO START THE TIMER!

        // Enable keyboard focus on the court area. When this component has the
        // keyboard focus, key events are handled by its key listener.
        setFocusable(true);

        // This key listener allows the square to move as long as an arrow key
        // is pressed, by changing the square's velocity accordingly. (The tick
        // method below actually moves the square.)
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    model.getPlayer().setVx(-SQUARE_VELOCITY);
                    leftHeld = true;
                } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    model.getPlayer().setVx(SQUARE_VELOCITY);
                    rightHeld = true;
                } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                    model.getPlayer().setVy(SQUARE_VELOCITY);
                    downHeld = true;
                } else if (e.getKeyCode() == KeyEvent.VK_UP) {
                    model.getPlayer().setVy(-SQUARE_VELOCITY);
                    upHeld = true;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    leftHeld = false;
                    if (!rightHeld) {
                        model.getPlayer().setVx(0);
                    } else {
                        model.getPlayer().setVx(SQUARE_VELOCITY);
                    }
                } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    rightHeld = false;
                    if (!leftHeld) {
                        model.getPlayer().setVx(0);
                    } else {
                        model.getPlayer().setVx(-SQUARE_VELOCITY);
                    }
                } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                    downHeld = false;
                    if (!upHeld) {
                        model.getPlayer().setVy(0);
                    } else {
                        model.getPlayer().setVy(-SQUARE_VELOCITY);
                    }
                } else if (e.getKeyCode() == KeyEvent.VK_UP) {
                    upHeld = false;
                    if (!downHeld) {
                        model.getPlayer().setVy(0);
                    } else {
                        model.getPlayer().setVy(SQUARE_VELOCITY);
                    }
                }
            }

            // public void keyTyped(KeyEvent e) {}
        });

        this.status = status;
    }

    /**
     * (Re-)set the game to its initial state.
     */
    public void reset() {
        FLOOR_COLOR = new Color(192, 192, 192);
        WALL_COLOR = new Color(64, 64, 64);

        //poison = new Poison(COURT_WIDTH, COURT_HEIGHT);
        //snitch = new Circle(COURT_WIDTH, COURT_HEIGHT, Color.YELLOW);

        model = new DescendModel();
        rightHeld = false;
        leftHeld = false;
        upHeld = false;
        downHeld = false;

        status.setText("Running...");

        // Make sure that this component has the keyboard focus
        requestFocusInWindow();
    }

    /**
     * This method is called every time the timer defined in the constructor
     * triggers.
     */
    void tick() {
        // advance the square and snitch in their current direction.
        if (model.getGameState() == GameState.PLAYING) {
            model.movePlayer();
        }
        //snitch.move();

        // make the snitch bounce off walls...
        //snitch.bounce(snitch.hitWall());
        // ...and the mushroom
        //snitch.bounce(snitch.hitObj(poison));

        //check for the game end conditions
        GameState gameState = model.getGameState();
        if (gameState == GameState.LOSE) {
            status.setText("You lose!");
        }
        if (gameState == GameState.WIN) {
            status.setText("You win!");
        }
        if (gameState == GameState.PLAYING) {
            status.setText("Floor " + model.getCurrentFloor() + "/" + DescendModel.TOTAL_FLOORS);
        }

        // update the display
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int r = 0; r < model.numRows(); r++) {
            for (int c = 0; c < model.numCols(); c++) {
                Tile tile = model.getTile(r, c);
                if (tile == Tile.FLOOR) {
                    Color floor = new Color(FLOOR_COLOR.getRed() - model.getCurrentFloor() * 16,
                            FLOOR_COLOR.getGreen() - model.getCurrentFloor() * 16,
                            FLOOR_COLOR.getBlue() - model.getCurrentFloor() * 16);
                    g.setColor(floor);
                }
                if (tile == Tile.WALL) {
                    Color wall = new Color(WALL_COLOR.getRed() - model.getCurrentFloor() * 4,
                            WALL_COLOR.getGreen() - model.getCurrentFloor() * 4,
                            WALL_COLOR.getBlue() - model.getCurrentFloor() * 4);
                    g.setColor(wall);
                }
                if (tile == Tile.STAIRS) {
                    g.setColor(STAIRS_COLOR);
                }
                if (tile == Tile.SAVE) {
                    g.setColor(SAVE_COLOR);
                }
                g.fillRect(c * DescendModel.TILE_SIZE, r * DescendModel.TILE_SIZE,
                        DescendModel.TILE_SIZE, DescendModel.TILE_SIZE);
            }
        }
        model.getPlayer().draw(g);
        //snitch.draw(g);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(COURT_WIDTH, COURT_HEIGHT);
    }
}