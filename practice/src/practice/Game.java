package practice;

import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Game extends JPanel implements ActionListener, KeyListener {

    private static final int WINDOW_WIDTH = 500;
    private static final int WINDOW_HEIGHT = 500;
    private static final int CAR_WIDTH = 93;
    private static final int CAR_HEIGHT = 46;
    private static final int MAX_OPPONENTS = 20;

    private int crx, cry;
    private int car_x, car_y;
    private int speedX, speedY;
    private int nOpponent;
    private String[] imageLoc;
    private int[] lx, ly, speedOpponent;
    private int score, highScore;
    private boolean isFinished;
    private Timer timer;

    public Game() {
        initializeGame();
        setupTimer();
        setupKeyListener();
    }

    private void initializeGame() {
        crx = cry = -999;
        car_x = car_y = 300;
        speedX = speedY = 0;
        nOpponent = 0;
        lx = new int[MAX_OPPONENTS];
        ly = new int[MAX_OPPONENTS];
        imageLoc = new String[MAX_OPPONENTS];
        speedOpponent = new int[MAX_OPPONENTS];
        isFinished = false;
        score = highScore = 0;
    }

    private void setupTimer() {
        timer = new Timer(5, this);
        timer.start();
    }

    private void setupKeyListener() {
        addKeyListener(this);
        setFocusable(true);
    }

    public void actionPerformed(ActionEvent e) {
        moveRoad();
        repaint();
    }

    public void paint(Graphics g) {
        super.paint(g);
        Graphics2D obj = (Graphics2D) g;
        obj.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // ... (same as before)

        if (isFinished) {
            obj.drawImage(getToolkit().getImage("images/boom.png"), car_x - 30, car_y - 30, this);
        }

        if (nOpponent > 0) {
            for (int i = 0; i < nOpponent; i++) {
                obj.drawImage(getToolkit().getImage(imageLoc[i]), lx[i], ly[i], this);
            }
        }
    }

    public void moveRoad() {
        // ... (same as before)

        // Check for collision
        int diff;
        for (int i = 0; i < nOpponent; i++) {
            diff = car_y - ly[i];
            if ((ly[i] >= car_y && ly[i] <= car_y + CAR_HEIGHT) ||
                (ly[i] + CAR_HEIGHT >= car_y && ly[i] + CAR_HEIGHT <= car_y + CAR_HEIGHT)) {
                if (car_x + CAR_WIDTH >= lx[i] && !(car_x >= lx[i] + CAR_WIDTH)) {
                    handleCollision();
                }
            }
        }
    }

    private void handleCollision() {
        System.out.println("My car: " + car_x + ", " + car_y);
        System.out.println("Colliding car: " + lx[0] + ", " + ly[0]); // Assuming collision with the first opponent
        finish();
    }

    public void finish() {
        String str = "";
        isFinished = true;
        repaint();
        if (score == highScore && score != 0) {
            str = "\nCongratulations!!! It's a high score";
        }
        JOptionPane.showMessageDialog(this, "Game Over!!!\nYour Score: " + score + "\nHigh Score: " + highScore + str,
                "Game Over", JOptionPane.YES_NO_OPTION);
        timer.stop();
    }

    public void moveCar(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            speedX = 1;
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            speedX = -2;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            speedY = 1;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            speedY = -1;
        }
    }

    public void stopCar(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_DOWN) {
            speedX = 0;
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_RIGHT) {
            speedY = 0;
        }
    }

    public void keyPressed(KeyEvent e) {
        moveCar(e);
    }

    public void keyReleased(KeyEvent e) {
        stopCar(e);
    }

    public void keyTyped(KeyEvent e) {
    }

public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Car Racing Game");
            Game game = new Game();
            frame.add(game);
            frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
            frame.setVisible(true);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.addKeyListener(game);

            int count = 1;
            while (true) {
                game.moveRoad();
                game.repaint();
                try {
                    Thread.sleep(5);
                } catch (Exception ex) {
                    System.out.println(ex);
                }
                count++;

                if (game.nOpponent < 4 && count % 200 == 0) {
                    game.addOpponent();
                }
            }
        });
    }

    private void addOpponent() {
        if (nOpponent < MAX_OPPONENTS) {
            imageLoc[nOpponent] = "images/car_left_" + ((int) ((Math.random() * 100) % 3) + 1) + ".png";
            lx[nOpponent] = 499;
            int p = (int) (Math.random() * 100) % 4;
            if (p == 0) {
                p = 250;
            } else if (p == 1) {
                p = 300;
            } else if (p == 2) {
                p = 185;
            } else {
                p = 130;
            }
            ly[nOpponent] = p;
            speedOpponent[nOpponent] = (int) (Math.random() * 100) % 2 + 2;
            nOpponent++;
        }
    }
}

            
