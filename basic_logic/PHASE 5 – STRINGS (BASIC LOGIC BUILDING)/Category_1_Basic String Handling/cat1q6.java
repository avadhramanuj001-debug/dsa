//Count how many words are in a sentence

import java.util.Scanner;

public class cat1q6 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        str = str.trim();
        int c = 1;
        if (str == null || str.isEmpty()) {
            System.out.println("the given string is null or empty so there no words ");
        } else {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == ' ' && str.charAt(i-1) != ' ' && i != 0) {
                    c++;
                }
            }
            System.out.println("this many words " + c);
        }
    }
}
/*
explanation
we take string 
the trim it trim  do this remove the white space form start and end 
then we check if it null or empty by for null == null and for empty we do isempty() and then if it false and then we run the else and in that we run the for loop 
in that for loop goes 0 to str.length() and then check if chat at i is white space and before that white space is character should be character not white space and it should not be 0 then make the count ++ and if any of this is false then count will not increase  and then print the count 
*/