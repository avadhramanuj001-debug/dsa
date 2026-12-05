//Check if a number is a palindrome
import java.util.Scanner;

public class level2q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       int re = reverse(n);
       if(n == re) System.out.println(" the given number " + n +" is a palindrome " +re);
       else System.out.println(" it not the palindrome ");

    }
    public static int  reverse(int n){
        int temp =Math.abs(n);
        int digit = 0;
        do { 
           int temp1 = temp%10;
           digit = digit * 10 + temp1;
           temp= temp/10;
        } while (temp > 0);
        System.out.println(digit);
     return n<0 ? -digit : digit;
    }
}




//in this i am gone use the trick i found in github and google that i get when finding the other way of answering my pervious question so it may count as chating but here we are 