//Take a 3-digit number and determine if the middle digit is the largest, smallest, or neither.
package basic_logic.phase1.level3;

import java.util.Scanner;

public class level3q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mv = sc.nextInt();
        sc.close();
        int n1 = mv / 100;
        int tn2 = mv - n1 * 100;
        int n2 = tn2 / 10;
        int n3 = mv % 10;

        if (n2 > n1 && n2 > n3) {
            System.out.println("The middle digit is the largest.");
        } else if (n2 < n1 && n2 < n3) {
            System.out.println("The middle digit is the smallest.");
        } else {
            System.out.println("The middle digit is neither the largest nor the smallest.");
        }
    }
}
// my math is very weak and i need to work on it so yes the codeing part is not the new but the math is my mind is fucked right now 