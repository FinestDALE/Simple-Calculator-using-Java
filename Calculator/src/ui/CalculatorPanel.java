package src.ui;

import javax.swing.*;
import java.awt.*;
import src.engine.CalculatorEngine;

public class CalculatorPanel extends JPanel {
    private final CalculatorEngine engine;
    private final DisplayPanel displayPanel;
    private final ButtonPanel buttonPanel;

    public CalculatorPanel() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(20, 20, 30));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        engine = new CalculatorEngine();
        displayPanel = new DisplayPanel();
        buttonPanel = new ButtonPanel(engine, displayPanel);

        add(displayPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }
}
