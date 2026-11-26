package Looping;

import java.util.Scanner;

public class LoopingNo2scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 2; i <= 100; i += 2) {

            System.out.print(i + " ");

            if (i % 20 == 0) {
                System.out.println();
            }
        }

        sc.close();
    }
}

