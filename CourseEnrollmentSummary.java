import java.util.Scanner;

public class CourseEnrollmentSummary {
    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        // Prompt and input
        System.out.print("Enter course code: ");
        String courseCode = scnr.next();

        System.out.print("Enter section number: ");
        int section = scnr.nextInt();

        System.out.print("Enter number of credits: ");
        int credits = scnr.nextInt();

        System.out.print("Enter instructor last name: ");
        String instructor = scnr.next();

        // Output 
        System.out.println("Course:\t" + courseCode + "\tSection:\t" + section);
        System.out.println("Credits:\t" + credits + "\tInstructor:\t" + instructor);

        scnr.close();
    }
}
