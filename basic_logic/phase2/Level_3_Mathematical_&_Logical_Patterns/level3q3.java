//Print all numbers between a and b divisible by 7.

import java.util.Scanner;

public class level3q3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a >= b) {
            for (int i = a; i <= b; i++) {
                if (i % 7 == 0) {
                    System.out.print(" " + i + " ");
                }
            }
        } else if (a < b) {
            for (int i = b; i <= a; i++) {
                if (i % 7 == 0) {
                    System.out.print(" " + i + " ");
                }
            }
        }
    }
}


// till it easy now the main part start of this level 3 now it going  to begin 
