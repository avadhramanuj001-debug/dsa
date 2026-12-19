//Find the factorial of a number using recursion
import java.util.Scanner;

public class cat1q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        if(n1 == 0){
            System.out.println(1);
        }else {
        int fac = factorial(n1);
        System.out.println(fac);}
    }
    private  static  int  factorial(int n ){
        if(n == 1){
            return n;
        }
        return n*factorial(n-1);   
    }
}
/*
explanation
we take number from the user 
then call the function 
in that the base case when n = 1 if not the return n * function(n-1) it goes it that in return gives our answer 
 */