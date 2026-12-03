//Take three numbers and check if they can form a Pythagorean triplet.
import java.util.Scanner;

public class level5q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a <= 0 || b <= 0 || c <= 0)System.out.println(" not apply ");
        else if( a*a == b*b + c*c ||  b*b == a*a + c*c || c*c == a*a +b*b  ) 
        System.out.println("it pythagored triplet");
        else System.out.println(" it not");
        
    }
}
