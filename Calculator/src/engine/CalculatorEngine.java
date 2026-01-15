package src.engine;

import java.util.ArrayList;
import java.util.List;

public class CalculatorEngine {
    private final List<String> inputHistory;
    private double firstOperand;
    private String currentOperation;
    private boolean newNumber;
    private String currentInput;

    public CalculatorEngine() {
        this.inputHistory = new ArrayList<>();
        this.firstOperand = 0;
        this.currentOperation = "";
        this.newNumber = true;
        this.currentInput = "0";
    }

    public String appendNumber(String digit) {
        if (newNumber) {
            currentInput = digit;
            newNumber = false;
        } else {
            if (!currentInput.equals("0")) {
                currentInput += digit;
            } else {
                currentInput = digit;
            }
        }
        return getInputDisplay();
    }

    public String appendDecimal() {
        if (newNumber) {
            currentInput = "0.";
            newNumber = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        return getInputDisplay();
    }

    public String setOperation(String operation) {
        if (!currentOperation.isEmpty() && !newNumber) {
            calculate();
        } else {
            firstOperand = Double.parseDouble(currentInput);
        }
        inputHistory.add(currentInput);
        inputHistory.add(operation);
        currentOperation = operation;
        newNumber = true;
        return getInputDisplay();
    }

    public String calculate() {
        if (currentOperation.isEmpty()) {
            return currentInput;
        }

        double secondOperand = Double.parseDouble(currentInput);
        double result = performOperation(firstOperand, secondOperand, currentOperation);
        
        inputHistory.add(currentInput);
        currentInput = formatResult(result);
        currentOperation = "";
        newNumber = true;
        
        return currentInput;
    }

    private double performOperation(double first, double second, String operation) {
        return switch (operation) {
            case "+" -> first + second;
            case "-" -> first - second;
            case "×" -> first * second;
            case "÷" -> second != 0 ? first / second : 0;
            case "%" -> first % second;
            default -> first;
        };
    }

    private String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        }
        return String.format("%.6f", result).replaceAll("0+$", "").replaceAll("\\.$", "");
    }

    public String clear() {
        inputHistory.clear();
        firstOperand = 0;
        currentOperation = "";
        newNumber = true;
        currentInput = "0";
        return getInputDisplay();
    }

    public String toggleSign() {
        double value = Double.parseDouble(currentInput);
        currentInput = formatResult(-value);
        return currentInput;
    }

    public String getPercentage() {
        double value = Double.parseDouble(currentInput) / 100;
        currentInput = formatResult(value);
        return currentInput;
    }

    public String getInputDisplay() {
        StringBuilder sb = new StringBuilder();
        for (String item : inputHistory) {
            sb.append(item).append(" ");
        }
        if (sb.length() > 0) {
            sb.append(currentInput);
        } else {
            sb.append(currentInput);
        }
        return sb.toString().trim();
    }

    public String getCurrentInput() {
        return currentInput;
    }

    public void deleteLastCharacter() {
        if (currentInput.length() > 1) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
        } else {
            currentInput = "0";
        }
    }
}
