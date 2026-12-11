//Print the sum of all odd digits and even digits separately in a number
import java.util.Scanner;

public class level5q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        System.out.println("the number digit odd sum is " +oddnumber(n1));
        System.out.println("the given number digit even sum is "+evennumber(n1));
    }
    private static int oddnumber(int num){
        int sum = 0;
        int value = num;
        while(value > 0){
            int v2 = value % 10;
            if(v2 % 2 != 0) sum = sum + v2;
            value /= 10;
        }
      return sum;
    }

    private static int evennumber(int num){
        int sum = 0;
        int value = num;
        while(value > 0){
            int v2 = value % 10;
            if(v2 % 2 == 0) sum = sum + v2;
            value /= 10;
        }
      return sum;
    }
}

/*explanation 
we take the number the off odd number is call the oddnumber function 
in that first we make the digit take it one by one using %10 we take the last digit and goes it make value = 0 and in that if that digit is odd in add that in sum and if not nothing that and at loop end we value / 10 so it end 
now the same even just we take the even number and return them 
*/