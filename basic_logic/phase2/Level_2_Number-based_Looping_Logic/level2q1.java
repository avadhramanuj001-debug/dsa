//Count the number of digits in a given number.

import java.util.Scanner;

public class level2q1 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int number = 0;
        number  = Math.abs(num);

        int count = 0;
        if (number == 0) {
            System.out.println(" the total count of number " + count);
        } else {
            while (number > 0) {
                int temp = number % 10;
                count++;
                number = number / 10;
            }
            System.out.println("the total number  of the digit of the give in number is this " + count);
        }
    }
}
// this is good dry run and thinking before writing code do help.