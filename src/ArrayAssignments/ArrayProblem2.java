package ArrayAssignments;

public class ArrayProblem2 {
    public static void main(String[] args) {
        double[] temperatures = new double[]{(double)32.5F, (double)34.0F, 31.8, 33.2, 35.1};

        for(int i = 0; i < temperatures.length; ++i) {
            System.out.println("Day " + (i + 1) + ": " + temperatures[i]);
        }

        temperatures[2] = (double)32.0F;
        System.out.println("Updated temperature for the third day: " + temperatures[2]);
    }
}

