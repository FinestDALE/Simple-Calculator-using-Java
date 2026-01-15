package src;

import javax.swing.*;
import src.ui.CalculatorFrame;

public class Calculator {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalculatorFrame::new);
    }
}
