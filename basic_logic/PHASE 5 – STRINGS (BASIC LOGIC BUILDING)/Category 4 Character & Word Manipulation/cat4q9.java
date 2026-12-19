//Swap case: uppercase → lowercase and lowercase → uppercase.

import java.util.Scanner;

public class cat4q9 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n1.length(); i++) {
            char ch = n1.charAt(i);
            if (Character.isLowerCase(ch)) {
                ch = Character.toUpperCase(ch);
                sb.append(ch);
            } else if (Character.isUpperCase(ch)) {
                ch = Character.toLowerCase(ch);
                sb.append(ch);
            }else {
                sb.append(ch);
            }
        }
        System.out.println(sb);
    }
}
/*
explanation
first we take the string 
then run the loop  and check if it is lowercase then we convert into uppercase and append in sb
then else if if it's uppercase then we convert into lowercase and then append 
and else for number or space or just special symbol  we just append  directly without any thing  
and the print the new string 
*/