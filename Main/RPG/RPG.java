package RPG;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class RPG extends JPanel implements ActionListener, KeyListener {
    private class Tile 
    {
        int x;
        int y;

        Tile(int x, int y)
        {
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
    RPG(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);  
        addKeyListener(this);
        setFocusable(true);

        playerOne = new Tile(5, 5);
        playerTwo = new Tile(10,10);

        playerOneVelocityX = 0;
        playerOneVelocityY = 0;
        playerTwoVelocityX = 0;
        playerTwoVelocityY = 0;

        gameLoop = new Timer(100, this);
        gameLoop.start();
    }

    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) 
    {
        g.setColor(new Color(0, 70, 0));
        g.fill3DRect(playerOne.x * tileSize, playerOne.y * tileSize, tileSize, tileSize, true);
        g.setColor(Color.CYAN);
        g.fill3DRect(playerTwo.x * tileSize, playerTwo.y * tileSize, tileSize, tileSize, true);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        g.drawString("Player 1: WASD   Player 2: I=up K=down L=right J=left", 10, boardHeight - 10);
        if (gameOver1)
        {
            g.setColor(Color.red);
            g.drawString("Game Over: Player 1 Lost", tileSize - 16, tileSize);
            g.drawString("Press R to play again", tileSize - 16, tileSize + 20);
        }
        if (gameOver2)
        {
            g.setColor(Color.red);
            g.drawString("Game Over: PLayer 2 Lost", tileSize - 16, tileSize);
            g.drawString("Press R to play again", tileSize - 16, tileSize + 20);
        }
    }

    public void move()
    {
        playerOne.x += playerOneVelocityX;
        playerOne.y += playerOneVelocityY;
        playerTwo.x += playerTwoVelocityX;
        playerTwo.y += playerTwoVelocityY;

        if (isOutOfBounds(playerOne))
        {
            gameOver1 = true;
        }
        if (isOutOfBounds(playerTwo))
        {
            gameOver2 = true;
        }
    }
    public void LightAttack()
    {

    }
    private boolean isOutOfBounds(Tile player)
    {
        return player.x < 0 || player.x >= boardWidth / tileSize
                || player.y < 0 || player.y >= boardHeight / tileSize;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if (gameOver1)
        {
            gameLoop.stop();
        }
        if (gameOver2)
        {
            gameLoop.stop();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver1) {
            if (e.getKeyCode() == KeyEvent.VK_R) {
                restartGame();
            }
            return;
        }
         if (gameOver2) {
            if (e.getKeyCode() == KeyEvent.VK_R) {
                restartGame();
            }
            return;
        }
        if(e.getKeyCode() == KeyEvent.VK_E)
        {
            
        }
        if(e.getKeyCode() == KeyEvent.VK_Q)
        {
            LightAttack();
        }
        if(e.getKeyCode() == KeyEvent.VK_U)
        {
            LightAttack();
        }
        if(e.getKeyCode() == KeyEvent.VK_O)
        {

        }
        if(e.getKeyCode() == KeyEvent.VK_R)
        {

        }
        if(e.getKeyCode() == KeyEvent.VK_P)
        {

        }

        if (e.getKeyCode() == KeyEvent.VK_W)
        {
            playerOneVelocityX = 0;
            playerOneVelocityY = -1;
        }
        if (e.getKeyCode() == KeyEvent.VK_S)
        {
            playerOneVelocityX = 0;
            playerOneVelocityY = 1;
        }
        if (e.getKeyCode() == KeyEvent.VK_D)
        {
            playerOneVelocityX = 1;
            playerOneVelocityY = 0;
        }
        if (e.getKeyCode() == KeyEvent.VK_A )
        {
            playerOneVelocityX = -1;
            playerOneVelocityY = 0;
        }
        if (e.getKeyCode() == KeyEvent.VK_I)
        {
            playerTwoVelocityX = 0;
            playerTwoVelocityY = -1;
        }
        if (e.getKeyCode() == KeyEvent.VK_K)
        {
            playerTwoVelocityX = 0;
            playerTwoVelocityY = 1;
        }
        if (e.getKeyCode() == KeyEvent.VK_L)
        {
            playerTwoVelocityX = 1;
            playerTwoVelocityY = 0;
        }
        if (e.getKeyCode() == KeyEvent.VK_J)
        {
            playerTwoVelocityX = -1;
            playerTwoVelocityY = 0;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    private void restartGame() {
        playerOne.x = 5;
        playerOne.y = 5;
        playerTwo.x = 10;
        playerTwo.y = 10;
        playerOneVelocityX = 0;
        playerOneVelocityY = 0;
        playerTwoVelocityX = 0;
        playerTwoVelocityY = 0;
        gameOver1 = false;
        gameOver2 = false;
        gameLoop.start();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
