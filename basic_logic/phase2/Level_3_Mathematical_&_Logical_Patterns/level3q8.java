//Check if a number is a strong number (sum of factorials of digits = number).

import java.util.Scanner;

public class level3q8 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int check = n1;
        if (check <= 0) {
            System.out.println(" can 't be strong number");
        } else {
            int prod = 1;
            int sum = 0;
            int fac = check;
            while (check > 0) {
                    fac = check % 10;
                
                for (int i = 1; i <= fac; i++) {
                    prod = prod * i;
                }

                sum = sum + prod;
                prod = 1;
                check = check / 10;
            }
            if (sum == n1) {
                System.out.println(" the given number is strong number " + n1);
            } else {
                System.out.println(" the given number is not storng number ");
            }
        }
    }

}
// the same mistake or many more i guess the ones are how did my program run in my mind and in code is bit different so that lead me here 
