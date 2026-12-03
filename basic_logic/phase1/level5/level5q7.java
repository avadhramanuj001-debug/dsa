//Take a 3-digit number and check if the sum of the first and last digit equals the middle digit.
import java.util.Scanner;

public class level5q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        if(n1 >=100 && n1<=999 || n1>= -999 && n1<=-100){
         int d1 = n1/100;
         int d2 = (n1/10) %10;
         int d3 = n1%10;
        if( d1+d3 == d2 )System.out.println("yes it equal");
        else System.out.println("no");
        }else {
            System.out.println(" the number is invalid ");
        }
        
        
        
    }
}
//i still have some problem with this maths but we will work it out 
