package DecisionControlStructure3;

import javax.swing.*;

public class ASSIGNMENT3_JOPTION {
    public static void main(String[] args) {
        double nsat = Double.parseDouble(
                JOptionPane.showInputDialog("Enter NSAT score:"));

        double salary = Double.parseDouble(
                JOptionPane.showInputDialog(
                        "Enter parents' monthly salary:"));

        double entrance = Double.parseDouble(
                JOptionPane.showInputDialog(
                        "Enter entrance exam score:"));

        double average = (nsat + entrance) / 2;

        String result;

        if (salary > 10000 || nsat < 90 || entrance < 85) {
            result = "REJECTED";
        } else if (salary <= 3500 && average >= 91) {
            result = "ACCEPTED";
        } else {
            result = "FOR FURTHER STUDY";
        }

        JOptionPane.showMessageDialog(
                null,
                "NSAT Score: " + nsat
                        + "\nParents' Monthly Salary: " + salary
                        + "\nEntrance Exam Score: " + entrance
                        + "\nAverage Score: " + average
                        + "\nApplication: " + result
        );
    }
}

