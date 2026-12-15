//Check if a string is palindrome using recursion.

import java.util.Scanner;

public class level4q2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = "mom";
        String sub2 = "";
        int i = n1.length() - 1;
        reverse_String(n1, sub2, i);
    }

    private static void reverse_String(String n1, String sub2, int i) {
        if (sub2.length() == n1.length()) {
            palindrome(sub2, n1);
            return;
        }
        Character chr = n1.charAt(i);
        String sub1 = String.valueOf(chr);
        sub2 += sub1;
        reverse_String(n1, sub2, i - 1);
    }

    private static void palindrome(String sub2, String n1) {
        if (n1.equalsIgnoreCase(sub2)) {
            System.out.println("yes it palindrome string " + sub2 + " " + n1);
        }
        else {System.out.println("it not palindrome string " + sub2 + " " + n1);}
    }

}
/*
explanation
mostly same as the q1 just the difference is after the string is reverse we call the palindrome function in that we pass sub2 the reverse string and og n1 and if both are equals we say it palindrome if not then not palindrome  and right now we are ignore the case like if Mom and moM is will be different but we are using if i want we can make by equalsIgnoreCase by this then it will trite A and a as the same  */