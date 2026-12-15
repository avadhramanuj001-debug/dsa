//Print first n terms of a geometric progression (a, r)
import java.util.Scanner;

public class level3q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int a = sc.nextInt();
        int r = sc.nextInt();
        for(int i =1; i<=n1; i++){
            System.out.println(a);
            a *= r;
        }
    }
}
/*
explanation

we take n1 as the numbers of terms need 
we take a as the first terms and r as the difference  
question did not ask the whole number that why we takeing r as int 
then we run a loop form 1 to the number of terms given 
first we print a and then we multiple by r and that value stored in a 
and loop run again 

*/