package basic_logic.phase1.level4;
//Take a character and check if it is a letter, a digit, or neither.
import java.util.Scanner;

public class level4q1 {
     public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        char ch = sc.next().charAt(0);

        if(Character.isLetter(ch)) System.out.println("letter  " + ch);
        else if(Character.isDigit(ch)) System.out.println("digit " + ch);
        else System.out.println(" neither  "+ ch);
    }
}
// i did this by my self 
