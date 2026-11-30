//Check whether a number is a perfect square (without using the square root function).
import java.util.Scanner;
public class level3q10 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       int num = sc.nextInt();

       for(int i=1; i<=num; i++){
        int j = i*i;
        if(j==num){
            System.out.println("Yes");
            break;
        }
        else if(j>num){
            System.out.println("No");
            break;
        }
       }
   

    }
}
