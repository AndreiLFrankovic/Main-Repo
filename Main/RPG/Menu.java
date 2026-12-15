package RPG;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Menu {

    private static boolean knight1 = false;
    private static boolean king1 = false;
    private static boolean queen1 = false;
    private static boolean rook1 = false;
    private static boolean pawn1 = false;
    private static boolean bishop1 = false;
    private static boolean secret1 = false;

    public static void main(String[] args) {
        int boardWidth = 600;
        int boardHeight = boardWidth;
        JFrame frame = new JFrame("RPG");
        JPanel rpgPanel = new JPanel();
       
        JButton Knight = new JButton("Knight");
        JButton King = new JButton("King");
        JButton Queen = new JButton("Queen");
        JButton Rook = new JButton("Rook");
        JButton Pawn = new JButton("Pawn");
        JButton Bishop = new JButton("Bishop");
        JButton Secret = new JButton("       ");

        Knight.addActionListener(e -> PickCharKnight());
        Queen.addActionListener(e -> PickCharQueen());
        King.addActionListener(e -> PickCharKing());
        Rook.addActionListener(e -> PickCharRook());
        Bishop.addActionListener(e -> PickCharBishop());
        Pawn.addActionListener(e -> PickCharPawn());
        Secret.addActionListener(e -> PickCharSecret());

        rpgPanel.add(Knight);
        rpgPanel.add(Queen);
        rpgPanel.add(Rook);
        rpgPanel.add(Bishop);
        rpgPanel.add(King);
        rpgPanel.add(Pawn);
        rpgPanel.add(Secret);

        frame.add(rpgPanel);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void PickCharKnight() {
        clearClasses();
        knight1 = true;
    }

    public static void PickCharKing() {
        clearClasses();
        king1 = true;
    }

    public static void PickCharQueen() {
        clearClasses();
        queen1 = true;
    }

    public static void PickCharRook() {
        clearClasses();
        rook1 = true;
    }

    public static void PickCharSecret() {
        clearClasses();
        secret1 = true;
    }

    public static void PickCharBishop() {
        clearClasses();
        bishop1 = true;
    }

    public static void PickCharPawn() {
        clearClasses();
        pawn1 = true;
    }

    private static void clearClasses() {
        knight1 = false;
        king1 = false;
        queen1 = false;
        rook1 = false;
        pawn1 = false;
        bishop1 = false;
        secret1 = false;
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

