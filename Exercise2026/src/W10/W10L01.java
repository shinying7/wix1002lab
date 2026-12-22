package W10;

import java.util.Random;

class Number {
    private int[] numbers;

    // 10 random integers within 0 to 100
    public Number() {
        this(10, 100);
    }

    // n random integers within 0 to 100
    public Number(int n) {
        this(n, 100);
    }

    // n random integers within 0 to max
    public Number(int n, int max) {
        Random rand = new Random();
        numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = rand.nextInt(max + 1);
        }
    }

    public void displayAll() {
        System.out.print("All numbers    : ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public void displayEven() {
        System.out.print("Even numbers   : ");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    private boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public void displayPrime() {
        System.out.print("Prime numbers  : ");
        for (int num : numbers) {
            if (isPrime(num)) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    public int getMaximum() {
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public int getMinimum() {
        int min = numbers[0];
        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public double getAverage() {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return (double) sum / numbers.length;
    }

    private boolean isSquare(int num) {
        int root = (int) Math.sqrt(num);
        return root * root == num;
    }

    public void displaySquare() {
        System.out.print("Square numbers : ");
        for (int num : numbers) {
            if (isSquare(num)) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    public void display() {
        displayAll();
        displayEven();
        displayPrime();
        System.out.println("Maximum        : " + getMaximum());
        System.out.println("Minimum        : " + getMinimum());
        System.out.printf("Average        : %.2f\n", getAverage());
        displaySquare();
    }
}

// Tester class
public class W10L01 {
    public static void main(String[] args) {
        Number a = new Number();        // 10 random integers within 0 to 100
        Number b = new Number(5);       // 5 random integers within 0 to 100
        Number c = new Number(4, 50);   // 4 random integers within 0 to 50

        System.out.println("Number a");
        a.display();
        System.out.println("\nNumber b");
        b.display();
        System.out.println("\nNumber c");
        c.display();
    }
}
