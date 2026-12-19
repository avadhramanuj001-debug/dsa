//Find the sum of digits of a number (use loop).

import java.util.Scanner;

public class cat1q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int value = Math.abs(n1);
        int sum = 0;

        if(value >= 10){
        while(value > 0){
        int digits = value % 10;
        sum = sum + digits;
        value /= 10; 
        }
        System.out.println(sum);
    }else {
        System.out.println("this is the sum of the number " + value);
    }
        
    }
}
/*
explanation
first we take the value and then make abs 
then if bigger then or equal to  10 then it will do to while loop and take the last digit and sum it and make value /= 10 and after the loop end it will print 
  */