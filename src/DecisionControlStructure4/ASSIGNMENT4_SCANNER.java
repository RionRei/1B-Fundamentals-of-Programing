package DecisionControlStructure4;

import java.util.Scanner;

public class ASSIGNMENT4_SCANNER {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter citizenship code (C/N): ");
        String citizenship = sc.next().toUpperCase();

        System.out.print("Enter recommendee code (R/N): ");
        String recommendation = sc.next().toUpperCase();

        if (recommendation.equals("R") ||
                (height >= 200 && age >= 21 && age <= 25
                        && citizenship.equals("C"))) {
            System.out.println("Applicant ACCEPTED!");
        } else {
            System.out.println("Applicant REJECTED!");
        }

        sc.close();
    }

}
