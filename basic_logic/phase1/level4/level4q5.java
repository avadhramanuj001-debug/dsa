//Take income and age, and check if eligible for tax (age > 18 and income > 5 L).
package basic_logic.phase1.level4;

import java.util.Scanner;

public class level4q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        int  income = sc.nextInt();

        if(age > 18 && income > 500000 ) System.out.println("eligible for tax");
        else System.out.println(" no");
    }
}
