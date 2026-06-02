public class Task4 {
    public static void main(String[] args) {
        System.out.println("Table of values of sin(x°) for x from 0 to 90 degrees\n");

        for (int i = 0; i <= 90; i++) {
            double sinValue = Math.sin(Math.toRadians(i));
            System.out.printf("%3d°: %.4f\t", i, sinValue);

            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
    }
}