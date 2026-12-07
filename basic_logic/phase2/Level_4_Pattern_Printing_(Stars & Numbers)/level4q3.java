//Print n Stars on Same Line
import java.util.Scanner;

public class level4q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        for(int i=1; i<=n1; i++){
            System.out.print("*");
        }
        
    }
}

/*
explanation:
we use n1 for taking input form user 
run loop from 1 to n 
and for printing on the same line we use print 
*/