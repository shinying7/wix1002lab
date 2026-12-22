package W11;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

class Lecturer extends PersonProfile {
    private String[] courseCode = new String[50];
    private String[] courseName = new String[50];
    private int[] semester = new int[50];
    private String[] session = new String[50];
    private int[] creditHour = new int[50];
    private int[] numberOfStudents = new int[50];
    private int numberOfCourses = 0;
    private String fileName;

    public Lecturer(String name, char gender, String dateOfBirth, String fileName) {
        super(name, gender, dateOfBirth);
        this.fileName = fileName;
        readFile();
    }

    private void readFile() {
        try {
            Scanner in = new Scanner(new FileInputStream(fileName));
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] part = line.split(",");
                try {
                    semester[numberOfCourses] = Integer.parseInt(part[2].trim());
                    creditHour[numberOfCourses] = Integer.parseInt(part[4].trim());
                    numberOfStudents[numberOfCourses] = Integer.parseInt(part[5].trim());
                } catch (NumberFormatException e) {
                    continue;   // skip a heading line
                }
                courseCode[numberOfCourses] = part[0].trim();
                courseName[numberOfCourses] = part[1].trim();
                session[numberOfCourses] = part[3].trim();
                numberOfCourses++;
            }
            in.close();
        } catch (FileNotFoundException e) {
            System.out.println(fileName + " was not found");
        }
    }

    // compute the updated credit hour based on the number of students
    public double computeCreditHour(int creditHour, int students) {
        if (students >= 150) {
            return creditHour * 3;
        } else if (students >= 100) {
            return creditHour * 2;
        } else if (students >= 50) {
            return creditHour * 1.5;
        } else {
            return creditHour * 1;
        }
    }

    @Override
    public void display() {
        System.out.println("=== Lecturer Profile ===");
        super.display();
        System.out.println();
        System.out.println("=== Course Profile ===");
        System.out.printf("%-10s %-35s %-9s %-10s %-9s %-9s %-12s\n",
                "Code", "Course Name", "Semester", "Session", "Credit", "Students", "New Credit");
        double total = 0;
        for (int i = 0; i < numberOfCourses; i++) {
            double updated = computeCreditHour(creditHour[i], numberOfStudents[i]);
            total += updated;
            System.out.printf("%-10s %-35s %-9d %-10s %-9d %-9d %-12.1f\n",
                    courseCode[i], courseName[i], semester[i], session[i],
                    creditHour[i], numberOfStudents[i], updated);
        }
        System.out.printf("Total updated credit hour: %.1f\n", total);
    }
}

// Tester class
public class W11L03 {
    public static void main(String[] args) {
        Lecturer l = new Lecturer("Dr. Ahmad", 'M', "15/06/1980", "lecturer.txt");
        l.display();
    }
}
