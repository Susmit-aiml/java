import java.util.Scanner;

public class harrybhai_1_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();
        int total = a + b + c + d + e;
        float p = total/500.0f * 100.0f;
        System.out.println(total);
        System.out.println(p);
    }
}
