//If the sides form a valid triangle, determine whether it is equilateral, isosceles, or scalene.
package basic_logic.phase1.level2;

import java.util.Scanner;

public class level2q2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        sc.close();

        // to check if triangle side are valid or invalid 
        if (a + b > c && b + c > a && a + c > b) {
            System.out.println("valid");
            //now for the equilateral meaning all 3 side are equal 
            if (a == b && b == c) {
                System.out.println("the triangle is equilateral ");
            } // if only two side is equal then it call isosceles 
            else if (a == b || b == c || a == c) {
                System.out.println("the given triangle is isosceles ");
            } // and if any side is not equal to any side that it's call scalene 
            else {
                System.out.println(" the triangle is scalene");
            }
        } else {
            System.out.println("invaild");
        }

    }
}


// i need more thinking and dryrunning before the the finla code that will save me some time  