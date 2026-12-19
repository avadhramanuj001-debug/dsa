//Count how many spaces are there in a sentence.
import java.util.Scanner;

public class cat2q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
       String str = sc.nextLine();
       int space = 0;
       for (int idx = 0; idx < str.length(); idx++) {
             if(str.charAt(idx) == ' '){
                space++;
             }
       }
       System.out.println(space);
       
    }
}
/*
explanation 
we take the string run loop see the if condition and then if that charat that pos is whitespace we make the space++
and then print the space 


*/