package W10;

import java.util.Scanner;

class WeightCalculator {
    private int age;
    private double height;   // in cm

    public void input() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        age = input.nextInt();
        System.out.print("Enter your height (cm): ");
        height = input.nextDouble();
    }

    public double calculateWeight() {
        return (height - 100 + age / 10.0) * 0.9;
    }

    public void display() {
        System.out.println("Age               : " + age);
        System.out.println("Height            : " + height + " cm");
        System.out.printf("Recommended weight: %.2f kg\n", calculateWeight());
    }
}

// Tester class
public class W10L03 {
    public static void main(String[] args) {
        WeightCalculator w = new WeightCalculator();
        w.input();
        w.display();
    }
}
