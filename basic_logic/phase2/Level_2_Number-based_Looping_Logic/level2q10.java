//Print sum of first n terms of Fibonacci series.
import java.util.Scanner;

public class level2q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the number of terms need in this fibonacci series.");
        int n1 = sc.nextInt();
        int temp = 0;
        int s1 = 0;
        int s2 = 1;
        int sum = 0;
        for(int i=0; i<n1; i++){
          sum = sum + s1;
          temp = s1 + s2;
          s1 = s2;
          s2 = temp;
        }
        System.out.println("the sum of is "+n1 + " terms of fibonacci series is this  "+sum);
        
    }
}
// this is also do by me if i did this 4 year ago maybe i will at different place by now but what can be done to the paste that is left already we have right now is our present so be it ....

// and with that our level2 is also completed.