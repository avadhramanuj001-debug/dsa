//Count how many numbers between 1–500 are divisible by 7 but not by 5.
import java.util.Scanner;

public class level5q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        for(int i = 1; i<=500; i++){
           if(i % 7 == 0 && i % 5 != 0) count++;
        }
        System.out.println(count);
    }
}

/*
explanation
first we use new variable to count 
the run the loop i = 1 to 500
and conditione i % 7 and i % 5 != 0 that meaning if it divisible by 7 and not by 5 
then it increase the count by one if not nothing happen 
at the end if print the count  */