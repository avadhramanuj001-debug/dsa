//Remove all vowels from a string

import java.util.Scanner;

public class cat4q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        String str = "";
        for (int idx = 0; idx < n1.length(); idx++) {
            char ch = n1.charAt(idx);
            if (isvowel(ch)) {
            }else {
                str += ch;
            }
        }
        System.out.println(str);
    }
    private static boolean isvowel(char ch) {
        boolean bool = false;
        char arr[] = {'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'};
        for (int idx = 0; idx < arr.length; idx++) {
            if (ch == arr[idx]) {
                bool = true;
                break;
            }
        }
        return bool;
    }
}

/*
explanation
first we make the string actually  two string then run the loop and check if it has vowel if yes then we will not print and if not then we will take that and store in str and then print    */