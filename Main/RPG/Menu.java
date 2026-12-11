package RPG;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Menu {

    public static void main(String[] args) {
        int boardWidth = 600;
        int boardHeight = boardWidth;

        JFrame frame = new JFrame("RPG");
        JPanel rpgPanel = new JPanel();
        JButton snakeButton = new JButton("Play RPG");

        snakeButton.addActionListener(e -> openSnakeGame(boardWidth, boardHeight));
        rpgPanel.add(snakeButton);
        frame.add(rpgPanel);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private static void openSnakeGame(int boardWidth, int boardHeight) {
        JFrame snakeFrame = new JFrame("RPG");
        RPG snakeGame = new RPG(boardWidth, boardHeight);
        snakeFrame.add(snakeGame);
        snakeFrame.pack();
        snakeFrame.setLocationRelativeTo(null);
        snakeFrame.setResizable(false);
        snakeFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        snakeFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                snakeGame.requestFocusInWindow();
            }
        });
        snakeFrame.setVisible(true);
        snakeGame.requestFocusInWindow();
    }
}

