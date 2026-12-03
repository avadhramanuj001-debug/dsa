//Print the temp of first n natural numbers

import java.util.Scanner;

public class level1q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        
        int s = n1*(n1+1)/2; // this the formal to calculate n natural number in math 
        System.out.println(s);// we can use this as well if we don't want loop for this 
        
        int temp = 0;
        for(int i=1; i<=n1; i++){
         temp = temp + i;
        }
        int sum = temp;
        System.out.println("the sum of" + n1 +"natural number is this " + sum);
    }
}

//some times formal can work directly as well in this case it happen like that 
