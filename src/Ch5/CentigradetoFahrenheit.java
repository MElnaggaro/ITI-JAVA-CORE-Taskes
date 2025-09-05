package Ch5;

import java.util.Scanner;
import java.util.function.Function;

public class CentigradetoFahrenheit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Function<Double, Double> cToF = c -> (c * 9 / 5) + 32;
        System.out.print("Enter temperature in Centigrade: ");
        double celsius = scanner.nextDouble();
        double fahrenheit = cToF.apply(celsius);
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);
    }
}