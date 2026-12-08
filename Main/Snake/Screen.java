package Snake;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;

public class Screen {
    public static void main(String[] args)  throws Exception {
        int boardWidth = 600;
        int boardHeight = boardWidth;
        JFrame frame = new JFrame("Snake");
        frame.setVisible(true);
        frame.add(new SnakeGame(boardWidth, boardHeight));
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        SnakeGame snakeGame = new SnakeGame(boardWidth, boardHeight);
        frame.add(snakeGame);
        frame.pack();
        snakeGame.requestFocus();
       

       
        


    }
}
