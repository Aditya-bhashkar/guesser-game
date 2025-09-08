import javax.swing.*;
import java.awt.*;

public class GuesserGameGUI extends JFrame {
    private JTextField guesserField, player1Field, player2Field, player3Field;
    private JButton setGuesserBtn, checkBtn;
    private JLabel resultLabel;

    private int guesserNum;
    private boolean isGuesserSet = false;

    public GuesserGameGUI() {
        setTitle("Guesser Game (GUI Version)");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 5, 5));

        add(new JLabel("Guesser Number:"));
        guesserField = new JTextField();
        add(guesserField);

        setGuesserBtn = new JButton("Set Guesser Number");
        add(setGuesserBtn);
        add(new JLabel(""));

        add(new JLabel("Player 1 Number:"));
        player1Field = new JTextField();
        add(player1Field);

        add(new JLabel("Player 2 Number:"));
        player2Field = new JTextField();
        add(player2Field);

        add(new JLabel("Player 3 Number:"));
        player3Field = new JTextField();
        add(player3Field);

        checkBtn = new JButton("Check Winner");
        add(checkBtn);

        resultLabel = new JLabel("Result will be shown here", SwingConstants.CENTER);
        add(resultLabel);

        setGuesserBtn.addActionListener(e -> {
            try {
                guesserNum = Integer.parseInt(guesserField.getText());
                isGuesserSet = true;
                JOptionPane.showMessageDialog(this, "Guesser number is set!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number!");
            }
        });

        checkBtn.addActionListener(e -> {
            if (!isGuesserSet) {
                JOptionPane.showMessageDialog(this, "Set Guesser number first!");
                return;
            }
            try {
                int p1 = Integer.parseInt(player1Field.getText());
                int p2 = Integer.parseInt(player2Field.getText());
                int p3 = Integer.parseInt(player3Field.getText());

                resultLabel.setText(compare(guesserNum, p1, p2, p3));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid player numbers!");
            }
        });

        setVisible(true);
    }

    private String compare(int g, int p1, int p2, int p3) {
        boolean b1 = (g == p1);
        boolean b2 = (g == p2);
        boolean b3 = (g == p3);

        if (b1 && b2 && b3) return "🎉 All players won!";
        if (b1 && b2) return "Player 1 & Player 2 won!";
        if (b1 && b3) return "Player 1 & Player 3 won!";
        if (b2 && b3) return "Player 2 & Player 3 won!";
        if (b1) return "Player 1 won!";
        if (b2) return "Player 2 won!";
        if (b3) return "Player 3 won!";
        return "😢 No one won!";
    }

    public static void main(String[] args) {
        new GuesserGameGUI();
    }
}