package W10;

import java.util.Scanner;

class Fraction {
    private int numerator;
    private int denominator;

    public void input() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the numerator: ");
        setNumerator(input.nextInt());
        int d;
        do {
            System.out.print("Enter the denominator (not 0): ");
            d = input.nextInt();
        } while (d == 0);
        setDenominator(d);
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    // greatest common divisor using the Euclidean algorithm
    private int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public void displayLowestTerms() {
        int n = getNumerator();
        int d = getDenominator();
        int divisor = gcd(n, d);
        n /= divisor;
        d /= divisor;
        if (d < 0) {   // keep the negative sign on the numerator
            n = -n;
            d = -d;
        }
        System.out.print(getNumerator() + "/" + getDenominator() + " in lowest terms = ");
        if (d == 1) {
            System.out.println(n);
        } else {
            System.out.println(n + "/" + d);
        }
    }
}

// Tester class
public class W10L04 {
    public static void main(String[] args) {
        Fraction f = new Fraction();
        f.input();
        f.displayLowestTerms();
    }
}
