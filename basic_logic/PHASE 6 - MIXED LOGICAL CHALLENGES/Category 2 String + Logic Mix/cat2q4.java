//Replace every vowel in a string with its position (a=1, e=2...)

import java.util.Scanner;

public class cat2q4 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String str2 = "";
        for (int idx = 0; idx < str.length(); idx++) {
            char ch = str.charAt(idx);
            if (isvowel(ch)) {
                ch = convert(ch);
            }
             str2 += ch;
        }
        System.out.println(str2);

    }

    public static boolean isvowel(char ch) {
        ch = Character.toLowerCase(ch);
        char arr[] = {'a', 'e', 'i', 'o', 'u'};
        for (int idx = 0; idx < arr.length; idx++) {
            if (ch == arr[idx]) {
                return true;
            }
        }
        return false;
    }

    private static char convert(char ch) {
        ch = Character.toLowerCase(ch);
        if (ch == 'a') {
            ch = '1';
        }
        if (ch == 'e') {
            ch = '2';
        }
        if (ch == 'i') {
            ch = '3';
        }
        if (ch == 'o') {
            ch = '4';
        }
        if (ch == 'u') {
            ch = '5';
        }
       return  ch;
    }
}
/*
explanation
we make the two string then we take the each character and see if it is vowel or not if is vowel then we convert that into a = 1 to u = 5 in this way and return it and all the will append into the string  */