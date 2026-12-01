//Take a 3-digit number and check if all digits are distinct.

package basic_logic.phase1.level3;
import java.util.Scanner;
public class level3q1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mv = sc.nextInt();
        sc.close();
        int n1 = mv / 100;
        int tn2 = mv - n1 * 100;
        int n2 = tn2 / 10;
        int n3 = mv % 10;
        if (n1 == n2 || n2 == n3 || n1 == n3) {
            System.out.println(" the numbers are the same so the digits are not distinct");
        } else {
            System.out.println("the numbers are distinct");
        }

    }
}
