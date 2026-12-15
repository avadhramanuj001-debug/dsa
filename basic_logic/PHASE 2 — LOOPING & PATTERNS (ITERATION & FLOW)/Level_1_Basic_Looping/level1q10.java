//Print the product of digits of a given number

import java.util.Scanner;

public class level1q10 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int t1 = 0;
        int t2 = 1;
        if (n1 == 0) {
            System.out.println(" the answer for this question is 0 "); 
        }else {
            while (n1 > 0) {
                t1 = n1 % 10;
                t2 = t1 * t2;
                n1 = n1 / 10;
            }
            System.out.println(t2);
        }
    }
}
// need some input from the outside 