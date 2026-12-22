package W09;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

public class W09L03 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the text file name (e.g. text.txt): ");
        String fileName = keyboard.nextLine().trim();

        try {
            Scanner in = new Scanner(new FileInputStream(fileName));
            PrintWriter out = new PrintWriter(new FileOutputStream("reverse.txt"));
            while (in.hasNextLine()) {
                String line = in.nextLine();
                String reversed = "";
                for (int i = line.length() - 1; i >= 0; i--) {
                    reversed += line.charAt(i);
                }
                out.println(reversed);
                System.out.println(reversed);
            }
            in.close();
            out.close();
            System.out.println("Saved to reverse.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File was not found");
        }
        keyboard.close();
    }
}
