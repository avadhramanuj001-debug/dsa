//Check if a number is prime or not
import java.util.Scanner;

public class level2q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        if(n1 <= 1 || n1 % 2 == 0 && n1 != 2){
            System.out.println(" the given number is not prime ");
        }else {
            boolean b1 = true;
            for(int i= 2; i< n1; i++){
                if(n1 % i == 0){
                    b1 = false;
                }
           
            }if(b1){
                System.out.println("this is the prime number ");
            }else {
                System.out.println(" the given number is not prime ");
            }
        }
    }
}
// some times even the easy looking and hard looking one is even harder 