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

    Tile snakeHead;

    Timer gameLoop;
    int velocityX;
    int velocityY;
    boolean gameOver = false;   

    RPG(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);  
        addKeyListener(this);
        setFocusable(true);

        snakeHead = new Tile(5, 5);

        velocityX = 0;
        velocityY = 0;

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
        g.fill3DRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize, true);

        if (gameOver)
        {
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.PLAIN, 16));
            g.drawString("Game Over", tileSize - 16, tileSize);
            g.drawString("Press R to play again", tileSize - 16, tileSize + 20);
        }
    }

    public void move()
    {
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        if (snakeHead.x < 0 || snakeHead.x >= boardWidth / tileSize
                || snakeHead.y < 0 || snakeHead.y >= boardHeight / tileSize)
        {
            gameOver = true;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if (gameOver)
        {
            gameLoop.stop();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (gameOver) {
            if (e.getKeyCode() == KeyEvent.VK_R) {
                restartGame();
            }
            return;
        }

        if (e.getKeyCode() == KeyEvent.VK_W && velocityY != 1)
        {
            velocityX = 0;
            velocityY = -1;
        }
        if (e.getKeyCode() == KeyEvent.VK_S && velocityY != -1)
        {
            velocityX = 0;
            velocityY = 1;
        }
        if (e.getKeyCode() == KeyEvent.VK_D && velocityX != -1)
        {
            velocityX = 1;
            velocityY = 0;
        }
        if (e.getKeyCode() == KeyEvent.VK_A && velocityX != 1)
        {
            velocityX = -1;
            velocityY = 0;
        }
    }

    private void restartGame() {
        snakeHead.x = 5;
        snakeHead.y = 5;
        velocityX = 0;
        velocityY = 0;
        gameOver = false;
        gameLoop.start();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}
