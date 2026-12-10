package RPG;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Menu {

    public static void main(String[] args) {
        int boardWidth = 600;
        int boardHeight = boardWidth;

        JFrame frame = new JFrame("RPG");
        JPanel RPG = new JPanel();

        frame.add(RPG);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        RPG.requestFocus();
    }
}

