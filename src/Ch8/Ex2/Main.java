package Ch8.Ex2;

public class Main {
	public static void main(String[] args) {
	Complex<Double> c1 = new Complex<>(3.0, 2.0);
	Complex<Double> c2 = new Complex<>(1.5, -4.0);

	Complex<Double> sum = Complex.add(c1, c2);
	Complex<Double> diff = Complex.subtract(c1, c2);
	Complex<Double> prod = Complex.multiply(c1, c2);

	System.out.println("c1 = " + c1);
	System.out.println("c2 = " + c2);
	System.out.println("Sum = " + sum);
	System.out.println("Difference = " + diff);
	System.out.println("Product = " + prod);
	}
}
