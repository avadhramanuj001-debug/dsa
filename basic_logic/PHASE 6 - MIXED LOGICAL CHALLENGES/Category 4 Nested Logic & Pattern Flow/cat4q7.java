//Print pattern of increasing characters (A, AB, ABC...).
import java.util.Scanner;

public class cat4q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        for (int i = 1; i <=n1; i++) {
             char ch = 'A';
              for(int j = 1; j<=i; j++){
                  System.out.print(ch);
                  ch++;
              }
              System.out.println();
        }
        
    }
}
/*
explanation
first we take the row now many row we need 
then we star the first loop for row and the for column
we need in one more loop in that it will go from 0 to i and print ch and ch++  ABC can come
and we each time after the writing ch and reset in the loop so next line can start from  A only  */