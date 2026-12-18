//Take a string input and print its length
import java.util.Scanner;

public class cat1q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.next();
        System.out.println(n1 + " and it's length " + n1.length());
    }
}
/*
explanation
we take the input form the user by nextLine and for length we use .length() function and we use nextLine so we can take input as with white space and if we use next it will stop at the white space and after that the white space it will not take the input it will show and give the access to writ but it will not take that as input   */