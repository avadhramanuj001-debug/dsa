//Count consonants and vowels separately using recursion.

import java.util.Scanner;

public class level4q10 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        count(str,0,0,0);
    }

    private static void count(String str ,int count_v, int count_c, int i){
        if (i == str.length()) {
            System.out.println("this many consonants in the string " + count_c + " this many vowels "+ count_v);
            return;
        }
        Character chr = str.charAt(i);
        chr = Character.toLowerCase(chr);
        if (chr == 'a'|| chr == 'e' || chr == 'i' || chr == 'o' || chr == 'u') {
            count_v++;
        }
        else if(Character.isDigit(chr) || Character.isWhitespace(chr)){}
        else if(chr >= 'a' && chr <= 'z'){
        count_c++;
        } 
        else {}
        //question did not ask what if symbol or digit or anything else so my code also will not answer for that
        count(str, count_v, count_c, i + 1);

    }
}
/*
explanation 
we take normal string count_c = normal and count_v for vowel and i for where we are at in string index 
then we call function 
base case is if i == string length then we return and also print how many vowels and normal 
if not then first take the character and then we character and see if it vowel the count_v ++ and no then count_c++
and then we call the function again with new count_v and count_c and i+1   */