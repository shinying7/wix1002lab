package W09;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class W09L01 {
    public static void main(String[] args) {
        String[] code = {"WXES1116", "WXES1115", "WXES1110", "WXES1112"};
        String[] name = {"Programming I", "Data Structure", "Operating System", "Computing Mathematics I"};

        // write the table to the binary file
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("coursename.dat"));
            for (int i = 0; i < code.length; i++) {
                out.writeUTF(code[i]);
                out.writeUTF(name[i]);
            }
            out.close();
        } catch (IOException e) {
            System.out.println("Problem with file output");
        }

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a course code: ");
        String search = input.nextLine().trim();

        // read the binary file and look for the course code
        boolean found = false;
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("coursename.dat"));
            try {
                while (true) {
                    String c = in.readUTF();
                    String n = in.readUTF();
                    if (c.equalsIgnoreCase(search)) {
                        System.out.println("Course name: " + n);
                        found = true;
                        break;
                    }
                }
            } catch (EOFException e) {
                // reached the end of the file
            }
            in.close();
        } catch (IOException e) {
            System.out.println("Problem with file input");
        }

        if (!found) {
            System.out.println("Course code not found");
        }
        input.close();
    }
}
