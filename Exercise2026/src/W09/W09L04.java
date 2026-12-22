package W09;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class W09L04 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the text file name (e.g. text.txt): ");
        String fileName = keyboard.nextLine().trim();

        int characters = 0;
        int words = 0;
        int lines = 0;
        try {
            Scanner in = new Scanner(new FileInputStream(fileName));
            while (in.hasNextLine()) {
                String line = in.nextLine();
                lines++;
                characters += line.length();
                if (!line.isEmpty()) {
                    words += line.split(" ").length;
                }
            }
            in.close();
            System.out.println("Number of characters: " + characters);
            System.out.println("Number of words: " + words);
            System.out.println("Number of lines: " + lines);
        } catch (FileNotFoundException e) {
            System.out.println("File was not found");
        }
        keyboard.close();
    }
}
