package W09;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class W09L06 {
    public static void main(String[] args) {
        String[] productID = new String[100];
        String[] productName = new String[100];
        double[] productPrice = new double[100];
        int count = 0;

        // read all the products
        try {
            Scanner in = new Scanner(new FileInputStream("product.txt"));
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] part = line.split(",");
                try {
                    productPrice[count] = Double.parseDouble(part[2].trim());
                } catch (NumberFormatException e) {
                    continue;   // skip a heading line
                }
                productID[count] = part[0].trim();
                productName[count] = part[1].trim();
                count++;
            }
            in.close();
        } catch (FileNotFoundException e) {
            System.out.println("product.txt was not found");
            return;
        }

        // read each order and find its product
        try {
            Scanner in = new Scanner(new FileInputStream("order.txt"));
            System.out.printf("%-10s %-25s %-10s %-14s %-12s\n",
                    "ProductID", "ProductName", "Quantity", "PricePerUnit", "TotalPrice");
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] part = line.split(",");
                int quantity;
                try {
                    quantity = Integer.parseInt(part[2].trim());
                } catch (NumberFormatException e) {
                    continue;   // skip a heading line
                }
                String id = part[1].trim();

                for (int i = 0; i < count; i++) {
                    if (productID[i].equals(id)) {
                        double total = quantity * productPrice[i];
                        System.out.printf("%-10s %-25s %-10d %-14.2f %-12.2f\n",
                                id, productName[i], quantity, productPrice[i], total);
                        break;
                    }
                }
            }
            in.close();
        } catch (FileNotFoundException e) {
            System.out.println("order.txt was not found");
        }
    }
}
