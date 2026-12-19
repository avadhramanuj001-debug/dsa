//Check if a number is perfect (sum of factors equals number)
import java.util.Scanner;

public class cat1q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        if(n1 > 0){
            int sum = 0;
            for (int i = 1; i < n1; i++) {
                  if(n1 % i == 0){
                    sum = sum + i;
                  }
            }
            if(sum == n1) System.out.println("this is the perfect number " +n1);
            else System.out.println("it not the perfect number" + n1);
        }
        else {
            System.out.println("the neg number can't be perfect number ");
        }
    }
}
/*
explanation
first we take the number is pos then ok the we run the loop form 1 to that number and check all this divisors and then sum them if the answer of that sum is equal to the number we print this is the perfect number 
 */