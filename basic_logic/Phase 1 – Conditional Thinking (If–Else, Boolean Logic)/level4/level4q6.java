//Take two numbers and check if both are positive and their sum is less than 100. 
package basic_logic.phase1.level4;

import java.util.Scanner;

public class level4q6 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int  n2 = sc.nextInt();
        int n3 = n1+n2;
        if(n1 > 0 && n2> 0 && n3 < 100)   System.out.println("positive and less than 100");
        else System.out.println("no");
}


}
