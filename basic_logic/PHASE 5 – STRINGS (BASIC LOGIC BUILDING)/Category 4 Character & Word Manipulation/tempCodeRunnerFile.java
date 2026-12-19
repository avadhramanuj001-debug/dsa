//Remove all vowels from a string

import java.util.Scanner;

public class cat4q1 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();

        StringBuilder sb = new StringBuilder(n1);
        for (int idx = 0; idx < sb.length(); idx++) {
            char ch = n1.charAt(idx);
            if (isvowel(ch)) {
                sb.deleteCharAt(idx);
            }
        }
        n1 = sb.toString();
        System.out.println(n1);
    }

    private static boolean isvowel(char ch) {
        boolean bool = false;
        char arr[] = {'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'};
        for (int idx = 0; idx < arr.length; idx++) {
            if (ch == arr[idx]) {
                bool = true;
            }
        }
        return bool;
    }
}
