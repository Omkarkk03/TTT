import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class TicTacToe extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];
    JLabel status;

    boolean playerX = true;
    Queue<Integer> xMoves = new LinkedList<>();
    Queue<Integer> oMoves = new LinkedList<>();

    Color bgColor = new Color(30, 41, 59);
    Color btnColor = new Color(51, 65, 85);
    Color xColor = new Color(59, 130, 246);
    Color oColor = new Color(239, 68, 68);

    public TicTacToe() {
        setTitle("Advanced Tic Tac Toe");
        setSize(360, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bgColor);

        status = new JLabel("Player X Turn", SwingConstants.CENTER);
        status.setForeground(Color.WHITE);
        status.setFont(new Font("Segoe UI", Font.BOLD, 20));
        status.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(status, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 10, 10));
        grid.setBackground(bgColor);
        grid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(grid, BorderLayout.CENTER);

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Segoe UI", Font.BOLD, 42));
            buttons[i].setBackground(btnColor);
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(this);
            grid.add(buttons[i]);
        }

        JButton reset = new JButton("Reset Game");
        reset.setFont(new Font("Segoe UI", Font.BOLD, 16));
        reset.setBackground(new Color(99, 102, 241));
        reset.setForeground(Color.WHITE);
        reset.setFocusPainted(false);
        reset.addActionListener(e -> resetGame());
        add(reset, BorderLayout.SOUTH);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton btn = (JButton) e.getSource();
        int index = Arrays.asList(buttons).indexOf(btn);

        if (!btn.getText().equals("")) return;

        if (playerX) {
            handleMove("X", xColor, xMoves, index);
        } else {
            handleMove("O", oColor, oMoves, index);
        }

        if (checkWin()) {
            status.setText("Player " + (playerX ? "X" : "O") + " Wins!");
            disableButtons();
            return;
        }
        playerX = !playerX;
        status.setText("Player " + (playerX ? "X" : "O") + " Turn");
    }

    void handleMove(String symbol, Color color, Queue<Integer> moves, int index) {
        if (moves.size() == 3) {
            int oldIndex = moves.poll();
            buttons[oldIndex].setText("");
        }
        moves.offer(index);
        buttons[index].setText(symbol);
        buttons[index].setForeground(color);
    }

    boolean checkWin() {
        int[][] win = {
            {0,1,2},{3,4,5},{6,7,8},
            {0,3,6},{1,4,7},{2,5,8},
            {0,4,8},{2,4,6}
        };

        for (int[] w : win) {
            String a = buttons[w[0]].getText();
            String b = buttons[w[1]].getText();
            String c = buttons[w[2]].getText();

            if (!a.equals("") && a.equals(b) && b.equals(c))
                return true;
        }
        return false;
    }

    void disableButtons() {
        for (JButton b : buttons)
            b.setEnabled(false);
    }

    void resetGame() {
        playerX = true;
        xMoves.clear();
        oMoves.clear();
        status.setText("Player X Turn");

        for (JButton b : buttons) {
            b.setText("");
            b.setEnabled(true);
        }
    }
    public static void main(String[] args) {
        new TicTacToe();
    }
}
