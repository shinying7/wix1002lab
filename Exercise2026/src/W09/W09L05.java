package W09;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class W09L05 {
    public static void main(String[] args) {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("person.dat"));
            int total = in.readInt();
            String[] name = new String[total];
            int[] age = new int[total];
            char[] gender = new char[total];

            for (int i = 0; i < total; i++) {
                name[i] = in.readUTF();
                age[i] = in.readInt();
                gender[i] = in.readChar();
            }
            in.close();

            // bubble sort by name, move age and gender together with the name
            for (int i = 0; i < total - 1; i++) {
                for (int j = 0; j < total - 1 - i; j++) {
                    if (name[j].compareToIgnoreCase(name[j + 1]) > 0) {
                        String tempName = name[j];
                        name[j] = name[j + 1];
                        name[j + 1] = tempName;

                        int tempAge = age[j];
                        age[j] = age[j + 1];
                        age[j + 1] = tempAge;

                        char tempGender = gender[j];
                        gender[j] = gender[j + 1];
                        gender[j + 1] = tempGender;
                    }
                }
            }

            System.out.printf("%-25s %-5s %-8s\n", "Name", "Age", "Gender");
            for (int i = 0; i < total; i++) {
                String g = (gender[i] == 'M' || gender[i] == 'm') ? "Male" : "Female";
                System.out.printf("%-25s %-5d %-8s\n", name[i], age[i], g);
            }
        } catch (IOException e) {
            System.out.println("Problem with file input: " + e.getMessage());
        }
    }
}
