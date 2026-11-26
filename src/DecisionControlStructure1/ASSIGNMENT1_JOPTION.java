package DecisionControlStructure1;

import javax.swing.*;

public class ASSIGNMENT1_JOPTION {   public static void main(String[] args) {
    String input = JOptionPane.showInputDialog(
            "Enter year:");

    int year = Integer.parseInt(input);

    if ((year % 400 == 0) ||
            (year % 4 == 0 && year % 100 != 0)) {
        JOptionPane.showMessageDialog(
                null, year + " is a Leap Year.");
    } else {
        JOptionPane.showMessageDialog(
                null, year + " is not a Leap Year.");
    }
}
}


