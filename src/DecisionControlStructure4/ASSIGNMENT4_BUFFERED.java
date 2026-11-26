package DecisionControlStructure4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ASSIGNMENT4_BUFFERED {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.print("Enter height in cm: ");
        double height = Double.parseDouble(br.readLine());

        System.out.print("Enter age: ");
        int age = Integer.parseInt(br.readLine());

        System.out.print("Enter citizenship code (C/N): ");
        String citizenship = br.readLine().toUpperCase();

        System.out.print("Enter recommendee code (R/N): ");
        String recommendation = br.readLine().toUpperCase();

        if (recommendation.equals("R") ||
                (height >= 200 && age >= 21 && age <= 25
                        && citizenship.equals("C"))) {
            System.out.println("Applicant ACCEPTED!");
        } else {
            System.out.println("Applicant REJECTED!");
        }
    }
}


