package Looping;

import java.util.Scanner;

public class LoopingNo3scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = 20000.00;
        double amount;

        System.out.println("Starting Balance: " + balance);

        System.out.print("Enter amount (0 to stop): ");
        amount = sc.nextDouble();

        while (amount != 0) {

            if (amount > 0) {
                balance += amount;
                System.out.println("Deposit Successful!");
            }

            else if (amount < 0) {

                if (Math.abs(amount) <= balance) {
                    balance += amount;
                    System.out.println("Withdrawal Successful!");
                }

                else {
                    System.out.println("INSUFFICIENT FUNDS!");
                }
            }

            System.out.printf("Outstanding Balance: %.2f%n", balance);

            System.out.print("Enter amount (0 to stop): ");
            amount = sc.nextDouble();
        }

        System.out.printf("Final Balance: %.2f%n", balance);

        sc.close();
    }
}
