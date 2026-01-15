package src.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import src.engine.CalculatorEngine;

public class ButtonPanel extends JPanel {
    private final CalculatorEngine engine;
    private final DisplayPanel display;

    private static final String[] BUTTONS = {
        "C", "⌫", "%", "÷",
        "7", "8", "9", "×",
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "="
    };

    public ButtonPanel(CalculatorEngine engine, DisplayPanel display) {
        this.engine = engine;
        this.display = display;
        setLayout(new GridLayout(5, 4, 10, 10));
        setBackground(new Color(20, 20, 30));
        initializeButtons();
    }

    private void initializeButtons() {
        for (String btnText : BUTTONS) {
            if (btnText.isEmpty()) {
                add(new JLabel());
            } else {
                add(createButton(btnText));
            }
        }
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 20));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Styling
        if (text.equals("=")) {
            button.setBackground(new Color(0, 0, 0));
            button.setForeground(Color.WHITE);
        } else if (text.equals("C")) {
            button.setBackground(new Color(244, 67, 54));
            button.setForeground(Color.WHITE);
        } else if ("÷×-+%⌫".contains(text)) {
            button.setBackground(new Color(255, 152, 0));
            button.setForeground(Color.WHITE);
        } else {
            button.setBackground(new Color(70, 75, 100));
            button.setForeground(Color.WHITE);
        }

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(button.getBackground().brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (text.equals("=")) {
                    button.setBackground(new Color(0, 0, 0));
                } else if (text.equals("C")) {
                    button.setBackground(new Color(244, 67, 54));
                } else if ("÷×-+%⌫".contains(text)) {
                    button.setBackground(new Color(255, 152, 0));
                } else {
                    button.setBackground(new Color(70, 75, 100));
                }
            }
        });

        button.addActionListener(e -> handleButtonClick(text));
        return button;
    }

    private void handleButtonClick(String text) {
        switch (text) {
            case "C":
                engine.clear();
                break;
            case "⌫":
                String current = engine.getCurrentInput();
                if (current.length() > 1) {
                    engine.deleteLastCharacter();
                } else {
                    engine.clear();
                }
                break;
            case "=":
                engine.calculate();
                break;
            case "+/-":
                engine.toggleSign();
                break;
            case "%":
                engine.getPercentage();
                break;
            case ".":
                engine.appendDecimal();
                break;
            case "÷", "×", "-", "+":
                engine.setOperation(text);
                break;
            default:
                engine.appendNumber(text);
        }
        display.updateDisplay(engine.getInputDisplay(), engine.getCurrentInput());
    }
}
