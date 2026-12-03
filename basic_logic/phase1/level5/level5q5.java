//Take three numbers and check if they are in arithmetic progression
import java.util.Scanner;

public class level5q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        int n4 = n2 - n1 ;
        int n5 = n3 - n2;

        if(n5 == n4 ){// we take - mins and zero in this as well 
            System.out.println(" the numbers in arithmetic progression");
        }else{
            System.out.println(" it not ap ");
        }
    }
}

// sometimes look at the formal and try to think in way in most simple terms we can use in this and then convert that into the code 
