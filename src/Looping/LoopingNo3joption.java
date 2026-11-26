package Looping;

import javax.swing.*;

public class LoopingNo3joption {
    public static void main(String[] args) {

        double balance = 20000.00;
        double amount;

        JOptionPane.showMessageDialog(null,
                "Starting Balance: " + balance);

        amount = Double.parseDouble(
                JOptionPane.showInputDialog("Enter amount (0 to stop):")
        );

        while (amount != 0) {

            if (amount > 0) {
                balance += amount;

                JOptionPane.showMessageDialog(null,
                        "Deposit Successful!");
            }

            else if (amount < 0) {

                if (Math.abs(amount) <= balance) {
                    balance += amount;

                    JOptionPane.showMessageDialog(null,
                            "Withdrawal Successful!");
                }

                else {
                    JOptionPane.showMessageDialog(null,
                            "INSUFFICIENT FUNDS!");
                }
            }

            JOptionPane.showMessageDialog(null,
                    String.format("Outstanding Balance: %.2f", balance));

            amount = Double.parseDouble(
                    JOptionPane.showInputDialog("Enter amount (0 to stop):")
            );
        }

        JOptionPane.showMessageDialog(null,
                String.format("Final Balance: %.2f", balance));
    }
}


