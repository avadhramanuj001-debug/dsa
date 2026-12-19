//Remove the first and last character and print the remaining string.
import java.util.Scanner;

public class cat3q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = sc.nextLine();
        int it = n1.length()-1;
        int i = 0;

        StringBuilder sb = new StringBuilder(n1);
        sb.deleteCharAt(it);
        sb.deleteCharAt(i);
        n1 = sb.toString();
        System.out.println(n1);
        
    }
}
/*
explanation
first make string then we make int  it and i and then 
that hold 0 and last pos and then we delete that 

*/