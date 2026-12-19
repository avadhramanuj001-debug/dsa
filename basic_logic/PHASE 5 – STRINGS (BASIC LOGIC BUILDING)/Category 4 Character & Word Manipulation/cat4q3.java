//Replace all vowels with ‘*’
import java.util.Scanner;

public class cat4q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        String str = "";
        for (int idx = 0; idx < n1.length(); idx++) {
            char ch = n1.charAt(idx);
            if (isvowel(ch)) {
                ch = '*';
                str += ch;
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