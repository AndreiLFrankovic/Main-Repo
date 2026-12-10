package Snake;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;
//Things to add:
//Make it so that apples cant spawn on snake
//Movement bug is till there
public class SnakeGame extends JPanel implements ActionListener, KeyListener {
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
    ArrayList<Tile> snakeBody;
    Tile food;
    Random random;

    Timer gameLoop;
    int velocityX;
    int velocityY;
    boolean gameOver = false;   
    int highScore = 0;

    SnakeGame(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);  
        addKeyListener(this);
        setFocusable(true);

        snakeHead = new Tile(5, 5);
        snakeBody = new ArrayList<Tile>();
        food = new Tile(10, 10);
        random = new Random();
        placeFood();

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
     
        //Food
        g.setColor(Color.red);
     
         g.fill3DRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize, true);  

        //Snake
        g.setColor(new Color(0, 70, 0));
        g.fill3DRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize, true);

        g.setColor(new Color(0, 130, 0));
        for (int i = 0; i < snakeBody.size(); i++) {
            Tile snakePart = snakeBody.get(i);
            g.fill3DRect(snakePart.x * tileSize, snakePart.y * tileSize, tileSize, tileSize, true);
        }
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + snakeBody.size(), tileSize - 16, tileSize);
        g.setColor(Color.YELLOW);
        g.drawString("High Score: " + highScore, tileSize - 16, tileSize + 20);

        if (gameOver)
        {
            g.setColor(Color.red);
            g.drawString("Game Over", tileSize - 16, tileSize + 40);
            g.drawString("Press R to play again", tileSize - 16, tileSize + 60);
        }

    }
    public void placeFood()
    {
        food.x = random.nextInt(boardWidth/tileSize);
        food.y = random.nextInt(boardHeight/tileSize);
    }
    public boolean collision(Tile tile1, Tile tile2)

    {
        return tile1.x == tile2.x && tile1.y  == tile2.y;
    }
    public void move()
    {
        //
        //For the head of the snake
        if (collision(snakeHead, food))
        {
            snakeBody.add(new Tile(food.x, food.y));
            highScore = Math.max(highScore, snakeBody.size());
            placeFood();
        }
       for (int i = snakeBody.size()-1; i >= 0; i--)
       {
        Tile snakePart = snakeBody.get(i);
        if (i == 0)
        {
            snakePart.x = snakeHead.x;
            snakePart.y = snakeHead.y;
        }
        else
        {
            Tile prevSnakePart = snakeBody.get(i-1);
            snakePart.x = prevSnakePart.x;
            snakePart.y = prevSnakePart.y;
        }
       }
        snakeHead.x += velocityX;   
        snakeHead.y += velocityY;
        //Game Over
        for (int i = 0; i < snakeBody.size(); i++)
        {
            Tile snakePart = snakeBody.get(i);
            if (collision(snakeHead, snakePart))
            {
                gameOver = true;
            }
        }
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
        snakeBody.clear();
        velocityX = 0;
        velocityY = 0;
        gameOver = false;
        placeFood();
        gameLoop.start();
        repaint();
    }
    
    //unnecessary
    @Override
    public void keyPressed(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}
}
