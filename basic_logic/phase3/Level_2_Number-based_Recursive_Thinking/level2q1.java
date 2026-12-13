//Count the number of digits in a number recursively.

import java.util.Scanner;

public class level2q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        n1 = Math.abs(n1);
        if(n1 == 0) System.out.println("the number  "+ n1+ " of digit in given number is 1"); 
        else System.out.println("the number "+ n1+ " of digit in given number is "+ counting(n1, 0));
    }
    public static int counting(int n,int count){
        if(n <= 0) return count;
        return  counting(n/10,count+1);
    }
}

/*
explanation
first let see in main method we make neg number into pos and if n1 = 0 then we don't call the function
now if it not zero then we call the function  counting (int n , int count ) we take input and count as inout or parameter in this  
in that if base case <= 0 we return count 
and if not then we return count(n/10 , count + 1) we like this get the count of numbers that that number digit   */
