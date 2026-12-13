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

/*
explanation 
in this first in main method we do get the number and to do it abs so not neg number then call it 

in the function we do is the base case when the number is less then zero or equal we stop and give the sum 
if not then first we sum = sum + n % 10; we take the sum that is 0 then the last digit of number and sum them up then in return we call this function  again with n/10 each time and sum that we just get so next number will be 1 less digit 
*/
