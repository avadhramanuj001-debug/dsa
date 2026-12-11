//Print all numbers whose sum of digits is even (1–100).
import java.util.Scanner;

public class level5q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for(int i = 1; i<=100; i++){
            if(i % 2 == 0 ){
                sum = sum + i;
            }
        }
        System.out.println(sum);
        
    }
}
/*
explanation 
we take sum = 0
then run the loop from 1 too 100 
and if i % 2 == 0 that is even number we take sum = sum + i  
and at the end show that number in sum  */