//Print the reverse of a number (123 → 321).

import java.util.Scanner;

public class cat1q8 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int count = Count(n1);
        int value = Math.abs(n1);
        int n = 0;
        if (value >= 10) {
            int arr[] = new int[count];
            while (value > 0) {
                int digit = value % 10;
                arr[n] = digit;
                n++;
                value /= 10;
            }
            int rev = 0;
            for (int i = 0; i < arr.length; i++) {
                rev = rev * 10 + arr[i];
            }
            if(n1 <0) System.out.println("-" +rev);
            else System.out.println("-" +rev);
        } else {
            System.out.println("this is the reverse number" + value);
        }

    }

    public static int Count(int n) {
        int count = 0;
        int value = Math.abs(n);
        if (value >= 10) {
            while (value > 0) {
                int digit = value % 10;
                count++;
                value /= 10;
            }
        }
        return count;
    }
}
/*
explanation 
the digit part is already know we store in array 
then for print we take number and then * 10 + arr[i] meaning the next number 
like that we print 
 */