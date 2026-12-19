//Shift each character by 1 (e.g., “abc” → “bcd”).
import java.util.Scanner;

public class cat4q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for (char a : str.toCharArray()) {
            char ch = a;
            if(a != 'z' && a != 'Z'){
            ch++;}
            else if(a == 'z') {
                 ch = 'a';
            }
            else if(a == 'Z'){
                ch = 'A';
            }
            System.out.print(ch);
        }
        
    }
}
/*
explanation
first  we take the string and then we run the loop by converting to char array so only one character come then we see if the char is z or not if it's not z then we make the char ++ and then print and if it is Z/z then we make them A/a and then print   */