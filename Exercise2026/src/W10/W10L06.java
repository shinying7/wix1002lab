package W10;

class BurgerStall {
    private String id;
    private int burgerSold;
    private static int totalSold = 0;

    public BurgerStall(String id, int burgerSold) {
        this.id = id;
        this.burgerSold = burgerSold;
        totalSold += burgerSold;
    }

    // increment the number of burgers sold by the parameter value
    public void sold(int amount) {
        if (amount > 0) {
            burgerSold += amount;
            totalSold += amount;
        }
    }

    public String getId() {
        return id;
    }

    public int getBurgerSold() {
        return burgerSold;
    }

    public static int getTotalSold() {
        return totalSold;
    }

    public void display() {
        System.out.println("Stall " + id + " sold " + burgerSold + " burgers");
    }
}

// Tester class
public class W10L06 {
    public static void main(String[] args) {
        BurgerStall s1 = new BurgerStall("S001", 0);
        BurgerStall s2 = new BurgerStall("S002", 10);
        BurgerStall s3 = new BurgerStall("S003", 5);

        s1.sold(25);
        s2.sold(15);
        s3.sold(30);
        s1.sold(8);

        s1.display();
        s2.display();
        s3.display();
        System.out.println("Total burgers sold in all stalls: " + BurgerStall.getTotalSold());
    }
}
