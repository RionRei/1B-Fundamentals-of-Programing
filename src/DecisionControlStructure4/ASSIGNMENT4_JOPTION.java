package DecisionControlStructure4;

import javax.swing.*;

public class ASSIGNMENT4_JOPTION {
    public static void main(String[] args) {
        double height = Double.parseDouble(
                JOptionPane.showInputDialog("Enter height in cm:"));

        int age = Integer.parseInt(
                JOptionPane.showInputDialog("Enter age:"));

        String citizenship = JOptionPane.showInputDialog(
                "Enter citizenship code (C/N):").toUpperCase();

        String recommendation = JOptionPane.showInputDialog(
                "Enter recommendee code (R/N):").toUpperCase();

        String result;

        if (recommendation.equals("R") ||
                (height >= 200 && age >= 21 && age <= 25
                        && citizenship.equals("C"))) {
            result = "Applicant ACCEPTED!";
        } else {result = "Applicant ACCEPTED!";
            result = "Applicant REJECTED!";
        }

        JOptionPane.showMessageDialog(null, result);
    }

}
