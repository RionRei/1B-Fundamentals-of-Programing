package ArrayAssignments;

import java.util.Arrays;

public class ArrayProblem1 {
    public static void main(String[] args) {
        String[][] seats = new String[][]{{"Alice", "Bob", "Charlie"}, {"David", "Emma", "Frank"}};
        System.out.println("Person in the second row, third column: " + seats[1][2]);
        seats[0][1] = "Vacant";
        System.out.println("Updated Cinema Seating Chart: " + Arrays.deepToString(seats));
    }
}



