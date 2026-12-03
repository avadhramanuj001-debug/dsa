//Take three numbers and check if they can form a Pythagorean triplet.
import java.util.Scanner;

public class level5q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int pyth = a*a + b*b;
        int c1 = c*c;
        if(c1 == pyth){
            System.out.println(" it pthagored triplet");
        }else {
            System.out.println(" it not ");
        }
        
    }
}
