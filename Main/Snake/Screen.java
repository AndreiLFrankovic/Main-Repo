package Snake;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;

public class Screen {
    public static void main(String[] args)  throws Exception {
        int boardWidth = 600;
        int boardHeight = boardWidth;
        JFrame frame = new JFrame("Snake Game");
        frame.add(new SnakeGame(boardWidth, boardHeight));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(boardWidth, boardHeight);
        frame.setVisible(true);
        frame.setResizable(false);
        frame.getContentPane().setBackground(java.awt.Color.DARK_GRAY);
        frame.setLocationRelativeTo(null);

    }
}
