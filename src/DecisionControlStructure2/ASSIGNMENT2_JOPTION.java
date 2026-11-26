package DecisionControlStructure2;

import javax.swing.*;

public class ASSIGNMENT2_JOPTION {
    public static void main(String[] args) {
        double rate = Double.parseDouble(
                JOptionPane.showInputDialog("Enter hourly rate:"));

        double hours = Double.parseDouble(
                JOptionPane.showInputDialog("Enter hours worked:"));

        double grossPay = rate * hours;
        double taxRate;

        if (grossPay <= 2000) {
            taxRate = 0.10;
        } else if (grossPay <= 4000) {
            taxRate = 0.12;
        } else if (grossPay <= 10000) {
            taxRate = 0.15;
        } else {
            taxRate = 0.20;
        }

        double tax = grossPay * taxRate;
        double netPay = grossPay - tax;

        String result = String.format(
                "Gross Pay: Php %.2f%n" +
                        "Withholding Tax: Php %.2f%n" +
                        "Net Pay: Php %.2f",
                grossPay, tax, netPay);

        JOptionPane.showMessageDialog(null, result);
    }
}


