package Snake;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class SnakeGame extends JPanel {
    int boardWidth;
    int boardHeight;
    public SnakeGame(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardWidth = boardWidth;
        setBackground(Color.DARK_GRAY);
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
    }
}
