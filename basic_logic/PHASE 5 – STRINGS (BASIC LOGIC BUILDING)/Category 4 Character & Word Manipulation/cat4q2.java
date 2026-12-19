//Remove all spaces from a string.
import java.util.Scanner;

public class cat4q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        for (int idx = 0; idx < n1.length(); idx++) {
             char ch = n1.charAt(idx);
               if(ch != ' '){
                sb.append(ch);
            }
        }
        System.out.println(sb);
    }
}
/*
explanation
first we make the string and then builder string that is empty and then we run the for loop 
in that we check if the character is space if yes then we will not put it in append and if no then we will append into string builder 
 */