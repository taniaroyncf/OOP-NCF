import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        // nextInt()
        System.out.print("Enter an integer: ");
        int intValue = scnr.nextInt();

        // nextDouble()
        System.out.print("Enter a decimal number: ");
        double doubleValue = scnr.nextDouble();

        // Consume leftover newline
        scnr.nextLine();

        // next()
        System.out.print("Enter a single word: ");
        String word = scnr.next();

        // Consume leftover newline
        scnr.nextLine();

        // nextLine()
        System.out.print("Enter a full sentence: ");
        String sentence = scnr.nextLine();

        // Output all values
        System.out.println("\n--- You Entered ---");
        System.out.println("Integer: " + intValue);
        System.out.println("Double: " + doubleValue);
        System.out.println("Word: " + word);
        System.out.println("Sentence: " + sentence);

        scnr.close();
    }
}
