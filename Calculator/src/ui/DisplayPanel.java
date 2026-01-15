package src.ui;

import javax.swing.*;
import java.awt.*;

public class DisplayPanel extends JPanel {
    private final JLabel inputLabel;
    private final JLabel resultLabel;

    public DisplayPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(30, 35, 50));
        setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        setPreferredSize(new Dimension(450, 150));

        // Input display
        inputLabel = new JLabel("0");
        inputLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        inputLabel.setForeground(new Color(150, 150, 170));
        inputLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        // Result display
        resultLabel = new JLabel("0");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        resultLabel.setForeground(new Color(76, 175, 80));
        resultLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        add(Box.createVerticalGlue());
        add(inputLabel);
        add(Box.createVerticalStrut(10));
        add(resultLabel);
        add(Box.createVerticalGlue());
    }

    public void updateDisplay(String input, String result) {
        inputLabel.setText(input.isEmpty() ? "0" : input);
        resultLabel.setText(result);
    }

    public void updateResult(String result) {
        resultLabel.setText(result);
    }
}
