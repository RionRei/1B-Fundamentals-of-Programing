package DecisionControlStructure1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ASSIGNMENT1_BUFFERED {

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(System.in));

            System.out.print("Enter year: ");
            int year = Integer.parseInt(br.readLine());

            if ((year % 400 == 0) ||
                    (year % 4 == 0 && year % 100 != 0)) {
                System.out.println(year + " is a Leap Year.");
            } else {
                System.out.println(year + " is not a Leap Year.");
            }
        }
    }


