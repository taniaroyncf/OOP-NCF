import java.util.Scanner;

public class Scanner1 {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        System.out.println("Enter number of cucumbers");
        int numCucumbers;

        numCucumbers = scnr.nextInt();
        System.out.println("cucumbers: " + numCucumbers);

    }
}