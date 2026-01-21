import java.util.*;

public class first {




    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int a = 10;
        int b = 20;
        int age = sc.nextInt();
        if (age > 18) {
            System.out.println("You are older than 18");
        }
        else if (age < 18) {
            System.out.println("You are not older than 18");

        }
        int sum = a + b;
        int mul = m * n;
        System.out.println(sum);
        System.out.println(mul);
        System.out.println("Hello World");

    }
}
