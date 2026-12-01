//Take a single digit (0–9) and print its word form (“Zero” to “Nine”).
package basic_logic.phase1.level4;

import java.util.Scanner;
public class level4q7 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        switch (num) {
            case 0:
                System.out.println("Zero");
                break;
            case 1:
                System.out.println("ONe");
                break;
            case 2:
                System.out.println("TWO");
                break;
            case 3:
                System.out.println("Three");
                break;
            case 4:
                System.out.println("Four");
                break;
            case 5:
                System.out.println("Five");
                break;
            case 6:
                System.out.println("Six");
                break;
            case 7:
                System.out.println("Seven");
                break;
            case 8:
                System.out.println("Eight");
                break;
            case 9:
                System.out.println("Nine");
                break;
            default:
                throw new AssertionError();
        }
    }   
}