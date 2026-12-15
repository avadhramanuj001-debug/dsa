//Remove all spaces from a string recursively.

import java.util.Scanner;

public class level4q4 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String sub2 = "";
        space_remove(str, sub2, 0);
    }

    private static void space_remove(String str, String sub2, int i) {
        if (i == str.length()) {
            System.out.println(sub2);
            return;
        }
        String sub1 = "";
        Character chr = str.charAt(i);
        if (chr == ' ') {
        } else {
            sub1 = String.valueOf(chr);
            sub2 += sub1;
        }
        space_remove(str, sub2, i + 1);
    }
}
/*
explanation 
in main method we have two string one have the line or words and is empty and then we call space_remove with str , sub2 and i = 0
now in space_remove we apply this first base case is when i == str.length()
the we return sub2 and stop 
if not then first we make the new string 
then take character one by one using charat(i) that will take character for the string and i position 
then if that character = " " space we skip or do nothing and else we add the character into the string by string.valueof(char) the we add that string into the sub2 string 

and then we call it again and new sub2 and i +1 so we get new character of string  and this will make the new string remove all the space 
*/
