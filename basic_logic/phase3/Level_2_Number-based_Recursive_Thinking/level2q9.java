//Calculate the sum of first n odd numbers recursively.

import java.util.Scanner;

public class level2q9 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int sum = 0;
        int count = 0;
        System.out.println(sum_odd(number, sum, 1, count));
    }

    private static int sum_odd(int number, int sum, int n, int count) {
        if (count == number) {
            return sum;
        } else if (n % 2 != 0) {
            sum = sum + n;
            count++;
        }
        n++;
        return sum_odd(number, sum, n, count);

    }
}

    /*
explanation
the only difference in this and even number is that in here we are doing it for the odd number so only n % 2 ! =  0 is change nothing else   */
