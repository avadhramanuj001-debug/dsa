/*
1
0 1
0 1 0
1 0 1 0
1 0 1 0 1 
 */
import java.util.Scanner;

public class level4q15 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = 5;
        int value = 0;
        for (int i = 1; i <=n1; i++) {
             for(int j=1; j<=i; j++){
                value++;
               if(value % 2 == 0)
               {
                System.out.print( 0 +" ");
               }else {
                System.out.print(1 + " " );
               }
             }
             System.out.println();
        }
        
    }
}
/*
explanation 
first loop is for the how many lines or rows should be printed 
second is what to print in one line like columns 
we have one value variable that is zero before the loop run then inside the loop first we make the value ++ then if the value is even then we will print 0 and if odd then 1 value will go like that 
and we print that thing inside the if and else 
    
and at the end println for next line */