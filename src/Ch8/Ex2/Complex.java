package Ch8.Ex2;

// Generic class to represent complex numbers
public class Complex<T extends Number> {
    private T real;
    private T imag;

    public Complex(T real, T imag) {
        this.real = real;
        this.imag = imag;
    }

    public T getReal() {
        return real;
    }

    public T getImag() {
        return imag;
    }

    // Addition
    public static <T extends Number> Complex<Double> add(Complex<T> a, Complex<T> b) {
        double real = a.real.doubleValue() + b.real.doubleValue();
        double imag = a.imag.doubleValue() + b.imag.doubleValue();
        return new Complex<>(real, imag);
    }

    // Subtraction
    public static <T extends Number> Complex<Double> subtract(Complex<T> a, Complex<T> b) {
        double real = a.real.doubleValue() - b.real.doubleValue();
        double imag = a.imag.doubleValue() - b.imag.doubleValue();
        return new Complex<>(real, imag);
    }

    // Multiplication
    public static <T extends Number> Complex<Double> multiply(Complex<T> a, Complex<T> b) {
        double real = a.real.doubleValue() * b.real.doubleValue() - a.imag.doubleValue() * b.imag.doubleValue();
        double imag = a.real.doubleValue() * b.imag.doubleValue() + a.imag.doubleValue() * b.real.doubleValue();
        return new Complex<>(real, imag);
    }

    // Division
    public static <T extends Number> Complex<Double> divide(Complex<T> a, Complex<T> b) {
        double denominator = b.real.doubleValue() * b.real.doubleValue() + b.imag.doubleValue() * b.imag.doubleValue();
        double real = (a.real.doubleValue() * b.real.doubleValue() + a.imag.doubleValue() * b.imag.doubleValue())
                / denominator;
        double imag = (a.imag.doubleValue() * b.real.doubleValue() - a.real.doubleValue() * b.imag.doubleValue())
                / denominator;
        return new Complex<>(real, imag);
    }

    @Override
    public String toString() {
        return String.format("%s + %si", real, imag);
    }
}
