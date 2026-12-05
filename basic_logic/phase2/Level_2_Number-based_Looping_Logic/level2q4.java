//Find the sum of digits of a number

import java.util.Scanner;

public class level2q4 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
         int sum = 0;
        if (number == 0) {
            System.out.println("the sum of digits of this number is  this " + sum);
        } else {
           sum = dg_sum(number);
        System.out.println("the sum of digits of this number is  this " + sum);
        }
    }

    public static int dg_sum(int number) {
        int temp = number;
        int sum = 0;
        while (temp > 0) {
            int temp2 = temp % 10;
            sum = sum + temp2;
            temp = temp / 10;
        }
        return sum;
    }
}
//some times old question do help but what we can say just have open mind for the both some condition i do need to this in BORDER way 