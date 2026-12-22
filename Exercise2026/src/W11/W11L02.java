package W11;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

class PersonProfile {
    private String name;
    private char gender;
    private String dateOfBirth;

    public PersonProfile(String name, char gender, String dateOfBirth) {
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public void display() {
        System.out.println("Name          : " + name);
        System.out.println("Gender        : " + (gender == 'M' || gender == 'm' ? "Male" : "Female"));
        System.out.println("Date of birth : " + dateOfBirth);
    }
}

class Student extends PersonProfile {
    private String[] courseCode = new String[50];
    private String[] courseName = new String[50];
    private int[] semester = new int[50];
    private String[] session = new String[50];
    private int[] mark = new int[50];
    private int numberOfCourses = 0;
    private String fileName;

    public Student(String name, char gender, String dateOfBirth, String fileName) {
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
                    mark[numberOfCourses] = Integer.parseInt(part[4].trim());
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

    public String getGrade(int mark) {
        if (mark >= 85) return "A";
        else if (mark >= 75) return "A-";
        else if (mark >= 70) return "B+";
        else if (mark >= 65) return "B";
        else if (mark >= 60) return "B-";
        else if (mark >= 55) return "C+";
        else if (mark >= 50) return "C";
        else if (mark >= 45) return "D";
        else if (mark >= 35) return "E";
        else return "F";
    }

    @Override
    public void display() {
        System.out.println("=== Student Profile ===");
        super.display();
        System.out.println();
        System.out.println("=== Course Details ===");
        System.out.printf("%-10s %-35s %-9s %-10s %-5s %-5s\n",
                "Code", "Course Name", "Semester", "Session", "Mark", "Grade");
        for (int i = 0; i < numberOfCourses; i++) {
            System.out.printf("%-10s %-35s %-9d %-10s %-5d %-5s\n",
                    courseCode[i], courseName[i], semester[i], session[i], mark[i], getGrade(mark[i]));
        }
    }
}

// Tester class
public class W11L02 {
    public static void main(String[] args) {
        Student s = new Student("Lee Shin Ying", 'F', "01/01/2005", "course.txt");
        s.display();
    }
}
