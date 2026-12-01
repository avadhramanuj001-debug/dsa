//Check whether a given integer is single-digit, double-digit, or multi-digit.
package basic_logic.phase1.level3;

import java.util.Scanner;

public class level3q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        sc.close();
        if(n1 >= 0 && n1 <=9 || n1 >= -9 && n1 < 0){
            System.out.println(" single - digit");
        }else if (n1 >= 10 && n1 <= 99 || n1 >= -99 && n1 <= -10 ){
            System.out.println(" double - digit ");
        }else {
            System.out.println(" multi digit");
        }
    
    }

}
//some time think in more way not just in before the question only it will help you more 