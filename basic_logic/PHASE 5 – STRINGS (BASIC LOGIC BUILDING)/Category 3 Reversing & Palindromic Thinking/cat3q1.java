//1. Reverse a string without using built-in reverse.
import java.util.Scanner;

public class cat3q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String str2 = "";
        for(int i = str.length()-1; i>=0; i--){
            char ch = str.charAt(i);
            str2 += ch; 
        }
       System.out.println(str2);
    }
}
/*
explanation
first we take the string 1 and string  2 and then we run the loop form str.length-1 to 0 and take one character at time and store in str2 and then print the string 2  */