//Check if a number lies within the range [100, 999].
package basic_logic.phase1.level3;

import java.util.Scanner;

public class level3q8 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System .in);
        int n1 = sc.nextInt();
        sc.close();

        if(n1 >= 100 && n1<=999){
            System.out.println(" the number in the range of 100 and 999");
        }
    else System.out.println("no it not ");
    }
}
// do what is easy first then do to hard one 
