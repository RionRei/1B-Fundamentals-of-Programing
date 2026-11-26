package Looping;

import java.util.Scanner;

public class LoopingNo1scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int number, highest, lowest;

        System.out.println("Enter number 1:");
        number = sc.nextInt();

        highest = number;
        lowest = number;

        for (int i = 2; i <= 10; i++) {
            System.out.println("Enter number " + i + ":");
            number = sc.nextInt();

            if (number > highest) {
                highest = number;
            }

            if (number < lowest) {
                lowest = number;
            }
        }

        System.out.println("Highest Number: " + highest);
        System.out.println("Lowest Number: " + lowest);

        sc.close();
    }
}
