//Print the table of a given number (n × 1 to n × 10).
import java.util.Scanner;

public class level1q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        for (int i = 1; i <= 10; i++) System.out.println(n1*i);
    }
}
