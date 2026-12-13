//Count the number of digits in a number recursively.
import java.util.Scanner;

public class level2q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n = Math.abs(n1);
        System.out.println(" the number of digit in given number "+ n +" is this much "+ counting(n , 0));
        
    }
    public static int  counting(int n,int count){
        if(n <= 0) return count;
        return counting(n/10, count+1);
    }
}
