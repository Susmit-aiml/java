import java.util.Scanner;

public class harrybhai1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String s = sc.nextLine();

        // Using String.format for cleaner output
        System.out.println(String.format("Hello %s, have a good day", s));

        sc.close(); // Closing the scanner
    }
}