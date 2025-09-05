package Ch5;

import java.util.Scanner;
import java.util.function.Function;

public class TheInterface {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter coefficient a: ");
        double a = scanner.nextDouble();
        System.out.print("Enter coefficient b: ");
        double b = scanner.nextDouble();
        System.out.print("Enter coefficient c: ");
        double c = scanner.nextDouble();

        // Function to calculate discriminant
        Function<double[], Double> discriminant = coeffs -> coeffs[1] * coeffs[1] - 4 * coeffs[0] * coeffs[2];

        // Function to calculate root x1
        Function<double[], Double> root1 = coeffs -> {
            double d = discriminant.apply(coeffs);
            if (d < 0)
                return null;
            return (-coeffs[1] + Math.sqrt(d)) / (2 * coeffs[0]);
        };

        // Function to calculate root x2
        Function<double[], Double> root2 = coeffs -> {
            double d = discriminant.apply(coeffs);
            if (d < 0)
                return null;
            return (-coeffs[1] - Math.sqrt(d)) / (2 * coeffs[0]);
        };

        double[] coeffs = { a, b, c };
        double d = discriminant.apply(coeffs);
        if (a == 0) {
            System.out.println("Not a quadratic equation (a cannot be 0).");
        } else if (d < 0) {
            System.out.println("No real roots.");
        } else {
            double x1 = root1.apply(coeffs);
            double x2 = root2.apply(coeffs);
            if (x1 == x2) {
                System.out.println("One real root: x = " + x1);
            } else {
                System.out.println("Root 1: x = " + x1);
                System.out.println("Root 2: x = " + x2);
            }
        }
    }
}
