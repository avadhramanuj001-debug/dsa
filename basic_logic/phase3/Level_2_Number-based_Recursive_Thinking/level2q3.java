//Check if a number is a palindrome using recursion.

import java.util.Scanner;

public class level2q3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n = Math.abs(n1);
        int pn = getthenumber(n, 0);
        if (n == pn) {
            System.out.println("yes the number is palindrome"); 
        }else {
            System.out.println("no the number is not palindrome");
        }
    }

    public static int getthenumber(int n, int number) {
        if (n <= 0) {
            return number;
        }
        int n1 = n % 10;
        number = numberersenumber(n1, number);
        return getthenumber(n / 10, number);
    }

    public static int numberersenumber(int n, int rev) {
        rev = (rev * 10) + n;
        return rev;
    }
}
/*
explanation 
in this we use privouce question of reverseing the number and 
the in main checking if the number is palindrome or not  
*/