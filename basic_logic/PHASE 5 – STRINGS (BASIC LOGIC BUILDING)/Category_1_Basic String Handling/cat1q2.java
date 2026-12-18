//Print the first and last character of a string
import java.util.Scanner;

public class cat1q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
       
        System.out.println("the first char of string " +str.charAt(0));
        System.out.println("the last char of string " +str.charAt(str.length()-1));

        
    }
}

/*
explanation
for the chatacter if we want to take the character from the string we use charAt function that give us the character it work in index like array so it start from 0 and goes till str.length()-2 
 */