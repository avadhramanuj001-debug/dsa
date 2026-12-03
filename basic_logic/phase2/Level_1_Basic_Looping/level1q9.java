//Print the factorial of a given number

import java.util.Scanner;

public class level1q9 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int factorial = 1;
        for (int i = 1; i <= n1; i++) {
            factorial = i * factorial;
        } System.out.println(factorial);
    }
}
