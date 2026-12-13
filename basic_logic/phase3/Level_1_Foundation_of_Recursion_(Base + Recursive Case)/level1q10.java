//Find sum of digits of a number recursively.
import java.util.Scanner;

public class level1q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int sum = 0;
        int n  = Math.abs(n1);
        System.out.println(digits_sum(n,sum));
    }

    public static int  digits_sum(int n, int sum) {
        if(n <= 0) return sum;
        sum = sum + n % 10;
        return digits_sum(n/10 , sum); 
    }
}

