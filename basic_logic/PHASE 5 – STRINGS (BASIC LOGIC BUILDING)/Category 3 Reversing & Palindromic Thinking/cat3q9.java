//Reverse only characters, keeping digits in place
import java.util.Scanner;

public class cat3q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  str = sc.nextLine();
         StringBuilder sb = new StringBuilder(str);
        int left = 0;
        int right = str.length()-1;
        while(left < right){
            char left_c = str.charAt(left);
            char right_c = str.charAt(right);
            if(Character.isDigit(left_c) && Character.isDigit(right_c)){
                    left++;
                    right--;
            }
            else if(Character.isLetter(left_c) && Character.isLetter(right_c)){
                    char temp = left_c;
                    // left_c = right_c;
                    // right_c = temp;
                    sb.setCharAt(left, right_c);
                    sb.setCharAt(right, temp);
                    left++;
                    right--;

            }
            else if(Character.isLetter(left_c) && Character.isDigit(right_c)){
                     right--;
            }
            else if(Character.isLetter(right_c) && Character.isDigit(left_c)){
                left++;
            }
        }
        String str2 = sb.toString();
        System.out.println(str2);
    }
}
/*
explanation
first we make the string and then make the string builder why because we string are immutable we can't change it then we make the left and right two pointers that point at start and end and then we see each character check if it's digit or letter if digit we skip the pointer by 1 only the digit pointer no the other one and see if the next character is letter and when both are letter we swap there pos and then later we print them 
*/