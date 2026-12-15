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
    private static boolean knight2 = false;
    private static boolean king2 = false;
    private static boolean queen2 = false;
    private static boolean rook2 = false;
    private static boolean pawn2 = false;
    private static boolean bishop2 = false;
    private static boolean secret2 = false;

    public static void main(String[] args) {
        int boardWidth = 600;
        int boardHeight = boardWidth;
        JFrame frame = new JFrame("RPG");
        JPanel rpgPanel = new JPanel();
        JButton Hi = new JButton("Player One Selection Choices:");
        JButton Hi2 = new JButton("Player Two Selection Choices:");

        JButton Knight = new JButton("Knight");
        JButton King = new JButton("King");
        JButton Queen = new JButton("Queen");
        JButton Rook = new JButton("Rook");
        JButton Pawn = new JButton("Pawn");
        JButton Bishop = new JButton("Bishop");
        JButton Secret = new JButton("       ");
         JButton Knight2 = new JButton("Knight");
        JButton King2 = new JButton("King");
        JButton Queen2 = new JButton("Queen");
        JButton Rook2 = new JButton("Rook");
        JButton Pawn2 = new JButton("Pawn");
        JButton Bishop2 = new JButton("Bishop");
        JButton Secret2 = new JButton("       ");
        JButton Run = new JButton("When both player have picked there options please click this button to start");
        Knight.addActionListener(e -> PickCharKnight());
        Queen.addActionListener(e -> PickCharQueen());
        King.addActionListener(e -> PickCharKing());
        Rook.addActionListener(e -> PickCharRook());
        Bishop.addActionListener(e -> PickCharBishop());
        Pawn.addActionListener(e -> PickCharPawn());
        Secret.addActionListener(e -> PickCharSecret());

        Knight2.addActionListener(e -> PickCharKnight2());
        Queen2.addActionListener(e -> PickCharQueen2());
        King2.addActionListener(e -> PickCharKing2());
        Rook2.addActionListener(e -> PickCharRook2());
        Bishop2.addActionListener(e -> PickCharBishop2());
        Pawn2.addActionListener(e -> PickCharPawn2());
        Secret2.addActionListener(e -> PickCharSecret2());
        Run.addActionListener(e -> {
            String playerOneSelection = getPlayerOneSelection();
            String playerTwoSelection = getPlayerTwoSelection();
            if (playerOneSelection == null || playerTwoSelection == null) {
                javax.swing.JOptionPane.showMessageDialog(frame,
                        "Both players must choose a class before starting.");
                return;
            }
            openSnakeGame(boardWidth, boardHeight,
                    knight1, knight2, king2, king1, queen1, queen2, rook1, rook2,
                    pawn1, pawn2, bishop1, bishop2, secret1, secret2);
        });

        rpgPanel.add(Hi);
        rpgPanel.add(Knight);
        rpgPanel.add(Queen);
        rpgPanel.add(Rook);
        rpgPanel.add(Bishop);
        rpgPanel.add(King);
        rpgPanel.add(Pawn);
        rpgPanel.add(Secret);
        rpgPanel.add(Hi2);
         rpgPanel.add(Knight2);
        rpgPanel.add(Queen2);
        rpgPanel.add(Rook2);
        rpgPanel.add(Bishop2);
        rpgPanel.add(King2);
        rpgPanel.add(Pawn2);
        rpgPanel.add(Secret2);
        rpgPanel.add(Run);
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

    public static String getPlayerOneSelection() {
        if (knight1) return "Knight";
        if (king1) return "King";
        if (queen1) return "Queen";
        if (rook1) return "Rook";
        if (pawn1) return "Pawn";
        if (bishop1) return "Bishop";
        if (secret1) return "Secret";
        return null;
    }

    public static String getPlayerTwoSelection() {
        if (knight2) return "Knight";
        if (king2) return "King";
        if (queen2) return "Queen";
        if (rook2) return "Rook";
        if (pawn2) return "Pawn";
        if (bishop2) return "Bishop";
        if (secret2) return "Secret";
        return null;
    }

    //hIDFJBFAJHKGAFEBJKLVSDNKJL;VSZDJKNL;SVDJNL;BVSDJB,H.SDVBJM,SDG
    public static void PickCharKnight2() {
        clearClasses2();
        knight2 = true;
    }

    public static void PickCharKing2() {
        clearClasses2();
        king2 = true;
    }

    public static void PickCharQueen2() {
        clearClasses2();
        queen2 = true;
    }

    public static void PickCharRook2() {
        clearClasses2();
        rook2 = true;
    }

    public static void PickCharSecret2() {
        clearClasses2();
        secret2 = true;
    }

    public static void PickCharBishop2() {
        clearClasses2();
        bishop2 = true;
    }

    public static void PickCharPawn2() {
        clearClasses2();
        pawn2 = true;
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
     private static void clearClasses2() {
        knight2 = false;
        king2 = false;
        queen2 = false;
        rook2 = false;
        pawn2 = false;
        bishop2 = false;
        secret2 = false;
    }
    private static void openSnakeGame(int boardWidth, int boardHeight, boolean knight1, boolean knight2,
            boolean king2, boolean king1, boolean queen1, boolean queen2, boolean rook1, boolean rook2,
            boolean pawn1, boolean pawn2, boolean bishop1, boolean bishop2, boolean secret1, boolean secret2) {
        JFrame snakeFrame = new JFrame("RPG");
        RPG snakeGame = new RPG(boardWidth, boardHeight, knight1, knight2, king2, king1, queen1, queen2,
                rook1, rook2, pawn1, pawn2, bishop1, bishop2, secret1, secret2);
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

