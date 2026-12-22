package W10;

class Money {
    private int cents;   // the rounded amount, kept in cents to avoid decimal errors

    private static final int[] VALUES = {10000, 5000, 1000, 500, 100, 50, 20, 10, 5};
    private static final String[] NAMES = {"RM100", "RM50", "RM10", "RM5", "RM1",
                                           "50 cent", "20 cent", "10 cent", "5 cent"};

    public Money(double amount) {
        cents = round((int) Math.round(amount * 100));
    }

    // round according to the last digit of the cents
    private int round(int c) {
        int lastDigit = c % 10;
        if (lastDigit == 1 || lastDigit == 2) {
            return c - lastDigit;
        } else if (lastDigit == 3 || lastDigit == 4) {
            return c - lastDigit + 5;
        } else if (lastDigit == 6 || lastDigit == 7) {
            return c - lastDigit + 5;
        } else if (lastDigit == 8 || lastDigit == 9) {
            return c - lastDigit + 10;
        }
        return c;   // 0 or 5 does not change
    }

    public double getAmount() {
        return cents / 100.0;
    }

    public Money add(Money other) {
        return new Money((this.cents + other.cents) / 100.0);
    }

    public Money subtract(Money other) {
        if (this.cents < other.cents) {
            System.out.println("Cannot subtract a bigger amount, the result is set to RM0.00");
            return new Money(0);
        }
        return new Money((this.cents - other.cents) / 100.0);
    }

    public void display() {
        System.out.printf("Amount: RM%.2f\n", getAmount());
        int remaining = cents;
        for (int i = 0; i < VALUES.length; i++) {
            int count = remaining / VALUES[i];
            remaining = remaining % VALUES[i];
            if (count > 0) {
                System.out.println("  " + NAMES[i] + " x " + count);
            }
        }
    }
}

// Tester class
public class W10L07 {
    public static void main(String[] args) {
        Money m1 = new Money(10.13);
        Money m2 = new Money(186.48);

        System.out.println("m1 (10.13 after rounding)");
        m1.display();
        System.out.println("\nm2 (186.48 after rounding)");
        m2.display();

        System.out.println("\nm1 + m2");
        m1.add(m2).display();

        System.out.println("\nm2 - m1");
        m2.subtract(m1).display();

        System.out.println("\nRounding check:");
        double[] tests = {10.11, 10.12, 10.13, 10.14, 10.16, 10.17, 10.18, 10.19};
        for (double t : tests) {
            System.out.printf("%.2f -> %.2f\n", t, new Money(t).getAmount());
        }
    }
}
