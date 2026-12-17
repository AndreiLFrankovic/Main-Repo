package RPG;

import java.awt.*;
import java.awt.event.*;
import java.sql.Time;
import java.time.LocalTime;
import java.util.concurrent.TimeUnit;

import javax.swing.*;

public class RPG extends JPanel implements ActionListener, KeyListener {
    private class Tile {
        int x;
        int y;

        Tile(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    int boardWidth;
    int boardHeight;
    int tileSize = 25;

    Tile playerOne;
    Tile playerTwo;

    Timer gameLoop;
    int playerOneVelocityX;
    int playerOneVelocityY;
    int playerTwoVelocityX;
    int playerTwoVelocityY;
    boolean gameOver1 = false;
    boolean gameOver2 = false;
    boolean knight1;
    boolean knight2;
    boolean king2;
    boolean king1;
    boolean queen1;
    boolean queen2;
    boolean rook1;
    boolean rook2;
    boolean pawn1;
    boolean pawn2;
    boolean bishop1;
    boolean bishop2;
    boolean secret1;
    boolean secret2;
    private double specialBar = 0;
    private double specialBar1 = 0;
    private int playerOneLives = 3;
    private int playerTwoLives = 3;
    private int playerOneFacingX = 1;
    private int playerOneFacingY;
    private int playerTwoFacingX = -1;
    private int playerTwoFacingY;
    private int playerOneSwordX;
    private int playerOneSwordY;
    private int playerTwoSwordX;
    private int playerTwoSwordY;
    private double playerOneSwordLife;
    private double playerTwoSwordLife;
    private int playerOneSwordSpeedX;
    private int playerOneSwordSpeedY;
    private int playerTwoSwordSpeedX;
    private int playerTwoSwordSpeedY;
    private int playerMoveTick;

    public RPG(int boardWidth, int boardHeight, boolean knight1, boolean knight2, boolean king2,
            boolean king1, boolean queen1, boolean queen2, boolean rook1, boolean rook2,
            boolean pawn1, boolean pawn2, boolean bishop1, boolean bishop2,
            boolean secret1, boolean secret2) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        this.knight1 = knight1;
        this.knight2 = knight2;
        this.king2 = king2;
        this.king1 = king1;
        this.queen1 = queen1;
        this.queen2 = queen2;
        this.rook1 = rook1;
        this.rook2 = rook2;
        this.pawn1 = pawn1;
        this.pawn2 = pawn2;
        this.bishop1 = bishop1;
        this.bishop2 = bishop2;
        this.secret1 = secret1;
        this.secret2 = secret2;

        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);
        addKeyListener(this);
        setFocusable(true);

        playerOne = new Tile(5, 5);
        playerTwo = new Tile(10, 10);

        playerOneVelocityX = 0;
        playerOneVelocityY = 0;
        playerTwoVelocityX = 0;
        playerTwoVelocityY = 0;

        gameLoop = new Timer(100, this);
        gameLoop.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        if (playerOneSwordLife > 0) {
            g.setColor(Color.GRAY);
            g.fillRect(playerOneSwordX * tileSize, playerOneSwordY * tileSize, tileSize, tileSize);
        }
        if (playerTwoSwordLife > 0) {
            g.setColor(Color.GRAY);
            g.fillRect(playerTwoSwordX * tileSize, playerTwoSwordY * tileSize, tileSize, tileSize);
        }

        g.setColor(new Color(0, 70, 0));
        g.fill3DRect(playerOne.x * tileSize, playerOne.y * tileSize, tileSize, tileSize, true);
        g.setColor(Color.CYAN);
        g.fill3DRect(playerTwo.x * tileSize, playerTwo.y * tileSize, tileSize, tileSize, true);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        g.drawString("Player 1 lives: " + playerOneLives + "    Player 2 lives: "
                + playerTwoLives, 10, 20);
        
        g.drawString("P1: WASD move / Q/E/R to attack     P2: IJKL move / U/P/R to attack",
                10, boardHeight - 10);
        
        if (gameOver1) {
            g.setColor(Color.RED);
            g.drawString("Game Over: Player 1 Lost", tileSize - 16, tileSize);
            g.drawString("Press R to play again", tileSize - 16, tileSize + 20);
        }
        if (gameOver2) {
            g.setColor(Color.RED);
            g.drawString("Game Over: Player 2 Lost", tileSize - 16, tileSize);
            g.drawString("Press R to play again", tileSize - 16, tileSize + 20);
        }
    }

    public void move() {
        playerMoveTick++;
        if (playerMoveTick % 2 == 0) {
            playerOne.x += playerOneVelocityX;
            playerOne.y += playerOneVelocityY;
            playerTwo.x += playerTwoVelocityX;
            playerTwo.y += playerTwoVelocityY;
        }

        if (isOutOfBounds(playerOne) || playerOneLives <= 0) {
            gameOver1 = true;
        }
        if (isOutOfBounds(playerTwo) || playerTwoLives <= 0) {
            gameOver2 = true;
        }
        if (playerOneSwordLife > 0) {
            if (playerOneSwordX == playerTwo.x && playerOneSwordY == playerTwo.y) {
                specialBar1++;
                playerTwoLives--;
                playerOneSwordLife = 0;
            } else {
                playerOneSwordX += playerOneSwordSpeedX;
                playerOneSwordY += playerOneSwordSpeedY;
                playerOneSwordLife--;
                if (playerOneSwordX == playerTwo.x && playerOneSwordY == playerTwo.y) {
                    
                    specialBar1++;
                    playerTwoLives--;
                    playerOneSwordLife = 0;
                }
            }
            if (playerOneSwordX < 0 || playerOneSwordX >= boardWidth / tileSize
                    || playerOneSwordY < 0 || playerOneSwordY >= boardHeight / tileSize) {
                playerOneSwordLife = 0;
            }
        }
        if (playerTwoSwordLife > 0) {
            if (playerTwoSwordX == playerOne.x && playerTwoSwordY == playerOne.y) {
                specialBar++;
                playerOneLives--;
                playerTwoSwordLife = 0;
            } else {
                playerTwoSwordX += playerTwoSwordSpeedX;
                playerTwoSwordY += playerTwoSwordSpeedY;
                playerTwoSwordLife--;
                if (playerTwoSwordX == playerOne.x && playerTwoSwordY == playerOne.y) {
                    
                    specialBar++;
                    playerOneLives--;
                    playerTwoSwordLife = 0;
                }
            }
            if (playerTwoSwordX < 0 || playerTwoSwordX >= boardWidth / tileSize
                    || playerTwoSwordY < 0 || playerTwoSwordY >= boardHeight / tileSize) {
                playerTwoSwordLife = 0;
            }
        }
    }

    private boolean isOutOfBounds(Tile player) {
        return player.x < 0 || player.x >= boardWidth / tileSize
                || player.y < 0 || player.y >= boardHeight / tileSize;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if (gameOver1 || gameOver2) {
            gameLoop.stop();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver1 || gameOver2) {
            if (e.getKeyCode() == KeyEvent.VK_G) {
                restartGame();
            }
            return;
        }

        if (e.getKeyCode() == KeyEvent.VK_Q) {
            if (knight1) {
                
                playerOneSwordX = playerOne.x + playerOneFacingX;
                playerOneSwordY = playerOne.y + playerOneFacingY;
                playerOneSwordSpeedX = playerOneFacingX;
                playerOneSwordSpeedY = playerOneFacingY;

                playerOneSwordLife = 1.1;
            
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_U) {
            if (knight2) {
                playerTwoSwordX = playerTwo.x + playerTwoFacingX;
                playerTwoSwordY = playerTwo.y + playerTwoFacingY;
                playerTwoSwordSpeedX = playerTwoFacingX;
                playerTwoSwordSpeedY = playerTwoFacingY;
                playerTwoSwordLife = 2;
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_O)
        {
            if (knight2)
            {

            }
        }
         if (e.getKeyCode() == KeyEvent.VK_E)
        {
            if (knight1)
            {

            }
        }
         if (e.getKeyCode() == KeyEvent.VK_R)
        {
            if (knight1)
            {

            }
        }
         if (e.getKeyCode() == KeyEvent.VK_P)
        {
            if (knight2)
            {

            }
        }




        if (e.getKeyCode() == KeyEvent.VK_W) {
            playerOneVelocityX = 0;
            playerOneVelocityY = -1;
            playerOneFacingX = 0;
            playerOneFacingY = -1;
        }
        if (e.getKeyCode() == KeyEvent.VK_S) {
            playerOneVelocityX = 0;
            playerOneVelocityY = 1;
            playerOneFacingX = 0;
            playerOneFacingY = 1;
        }
        if (e.getKeyCode() == KeyEvent.VK_D) {
            playerOneVelocityX = 1;
            playerOneVelocityY = 0;
            playerOneFacingX = 1;
            playerOneFacingY = 0;
        }
        if (e.getKeyCode() == KeyEvent.VK_A) {
            playerOneVelocityX = -1;
            playerOneVelocityY = 0;
            playerOneFacingX = -1;
            playerOneFacingY = 0;
        }
        if (e.getKeyCode() == KeyEvent.VK_I) {
            playerTwoVelocityX = 0;
            playerTwoVelocityY = -1;
            playerTwoFacingX = 0;
            playerTwoFacingY = -1;
        }
        if (e.getKeyCode() == KeyEvent.VK_K) {
            playerTwoVelocityX = 0;
            playerTwoVelocityY = 1;
            playerTwoFacingX = 0;
            playerTwoFacingY = 1;
        }
        if (e.getKeyCode() == KeyEvent.VK_L) {
            playerTwoVelocityX = 1;
            playerTwoVelocityY = 0;
            playerTwoFacingX = 1;
            playerTwoFacingY = 0;
        }
        if (e.getKeyCode() == KeyEvent.VK_J) {
            playerTwoVelocityX = -1;
            playerTwoVelocityY = 0;
            playerTwoFacingX = -1;
            playerTwoFacingY = 0;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    private void restartGame() {
        playerOne.x = 5;
        playerOne.y = 5;
        playerTwo.x = 10;
        playerTwo.y = 10;
        playerOneVelocityX = 0;
        playerOneVelocityY = 0;
        playerTwoVelocityX = 0;
        playerTwoVelocityY = 0;
        playerOneLives = 3;
        playerTwoLives = 3;
        playerOneFacingX = 1;
        playerOneFacingY = 0;
        playerTwoFacingX = -1;
        playerTwoFacingY = 0;
        playerMoveTick = 0;
        playerOneSwordLife = 0;
        playerTwoSwordLife = 0;
        gameOver1 = false;
        gameOver2 = false;
        gameLoop.start();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}
