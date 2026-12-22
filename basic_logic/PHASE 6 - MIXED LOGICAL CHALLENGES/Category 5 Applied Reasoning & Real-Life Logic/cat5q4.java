//Simulate a simple calculator using switch-case.
import java.util.Scanner;

public class cat5q4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double n1 = sc.nextDouble(); // first number 
        double n2 = sc.nextDouble(); // second number 
        char ch = sc.next().charAt(0); // and what you want to do with it 

        switch (ch) {
            case '+':
                System.out.println(n1+n2);
                break;
             case '-':
                System.out.println(n1-n2);
                break;
             case '*':
                System.out.println(n1*n2);
                break;
             case '/':
                if(n2 == 0){
                    System.out.println("the n2 is zero so we can't give you the answer ");
                }else {
                    System.out.println(n1/n2);
                }
                break;
            default:
                System.out.println("invalid operator ");
        }       
    }
}
/*
explanation 
we take n1 and n2 and operator form the user and then whatever the user use a operator we do that right now only 4 + ,/,*,- we do this only for now and if n2 = 0 we do not divide 
 */