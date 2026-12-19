//Print the string after removing all digits.
import java.util.Scanner;

public class cat4q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = sc.nextLine();
        String str = "";
        for (int idx = 0; idx < n1.length(); idx++) {
            char ch = n1.charAt(idx);
             if(!Character.isDigit(ch)){
                str += ch;
             } 
        }
        System.out.println(str);
    }
}
/*
explanation
first we make the two string one og and one is empty 
then we run the loop and in that we check if the character is digit or not if it is not a digit we append the str with that ch and if it a digit we do not append it 
*/