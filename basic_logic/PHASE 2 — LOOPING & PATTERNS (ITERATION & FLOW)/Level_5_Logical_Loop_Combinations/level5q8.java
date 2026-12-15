//Print factorial of each number from 1 to n
import java.util.Scanner;

public class level5q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        for (int i = 1; i <=n1; i++){
            System.out.println(factorial(i));    
        }
    }
    private static int factorial(int num){
        int product = 1;
        for(int i = 1; i<=num; i++){
            product = product * i;
        }
        return product;
    }
}

/*
explanation 
first we run the loop that goes form  1 to n1 
and inside that we print factorial() function 
in that function  we use loop that goes from 1 to the i the number we have 
then in side the loop it product = product * i so it give factorial of given number 
and we return it 
now in side the loop first loop each i goes form this so we get 1 to n all the number factorial   
 */