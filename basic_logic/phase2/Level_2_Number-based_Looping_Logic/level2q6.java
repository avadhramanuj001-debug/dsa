//Check if a number is a perfect number.
import java.util.Scanner;

public class level2q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int temp = 0;
        if(n1 <= 0 || n1 % 2 != 0) System.out.println(" the number cant be perfect number ");
        else {
            for (int i=1; i <n1; i++) {
                if(n1 % i ==0){
                    temp = temp+i;
                }   
            }
           System.out.println(temp);
           if(temp == n1){
            System.out.println(" this number  perfect number" +n1 );
           }
           else {
            System.out.println(" it not a perfect number ");
           }
        }
        
    }
}
// in this the most help i got is from the google that tech me what is perfect number 