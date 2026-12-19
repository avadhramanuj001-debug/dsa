//Count how many alphabets are before ‘m’ and after ‘m’ in a given string

import java.util.Scanner;

public class cat2q7 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        int count_before = 0;
        int count_after = 0;

        for (char ch : n1.toCharArray()) {
            if (Character.isLetter(ch)) {
                if (ch >= 'a' && ch <'m' || ch >= 'A' && ch < 'M') {
                    count_before++;
                } else if (ch > 'm' && ch<='z' || ch > 'M' && ch <= 'Z') {
                    count_after++;
                }
                System.out.println("before" + count_before);
                System.out.println("after" + count_after);
            }
            else {
                System.out.println("the give character is not letter so we will not count that in any thing ");
            }
        }
    }
}

/*
explanation
first we take the string and then count_before and after the we run the loop and check first if it 's letter or not if it is letter then check if that is come before m or after m and then make the count before ++ or count after and then print it 
*/