//Count the number of digits, letters, and special characters in a string.

import java.util.Scanner;

public class cat2q2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        int digits = 0;
        int letters = 0;
        int special_ch = 0;
        for (int i = 0; i < n1.length(); i++) {
            char ch = n1.charAt(i);
            if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isLetter(ch)) {
                letters++;
            } else if (Character.isWhitespace(ch)) {

            } else {
                special_ch++;
            }
        }
        System.out.println("digits" + digits + "letters" + letters + "special characters" + special_ch);
    }
}
/*
explanation
first we take the string then we run the loop in that we store our character at ch and then check if it digit or letter or iswhitespace or special character and then after the loop print it  */