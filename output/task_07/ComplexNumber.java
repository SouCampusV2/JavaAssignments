public class ComplexNumber {
    private double real;
    private double imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    public void add(double real, double imaginary) {
        System.out.println("Debug complex add: this=" + this + ", add=(" + real + "," + imaginary + ")");
        this.real += real;
        this.imaginary += imaginary;
    }

    public void subtract(double real, double imaginary) {
        System.out.println("Debug complex sub: this=" + this + ", sub=(" + real + "," + imaginary + ")");
        this.real -= real;
        this.imaginary -= imaginary;
    }

    public static ComplexNumber addNumbers(ComplexNumber a, ComplexNumber b) {
        if (a == null || b == null) return null;
        return new ComplexNumber(a.real + b.real, a.imaginary + b.imaginary);
    }

    public static ComplexNumber subtractNumbers(ComplexNumber a, ComplexNumber b) {
        if (a == null || b == null) return null;
        return new ComplexNumber(a.real - b.real, a.imaginary - b.imaginary);
    }

    @Override
    public String toString() {
        if (imaginary >= 0) {
            return real + " + " + imaginary + "i";
        }
        return real + " - " + (-imaginary) + "i";
    }
}

