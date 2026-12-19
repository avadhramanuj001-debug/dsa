//Reverse string but skip spaces

import java.util.Scanner;

public class cat3q10 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder(str);
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            char left_c = str.charAt(left);
            char right_c = str.charAt(right);
            if (Character.isWhitespace(right_c)) {
                right--; 
            }else if (Character.isWhitespace(left_c)) {
                left++; 
            }
            else {
                char temp = left_c;
                sb.setCharAt(left, right_c);
                sb.setCharAt(right, temp);
                left++;
                right--;
            }
        }
        String st = sb.toString();
        System.out.println(st);

    }
}
/*
explanation
the most thing are the same as last question in this we are looking for whitespace and if found we move pointer way and if not the swap the character 
 */