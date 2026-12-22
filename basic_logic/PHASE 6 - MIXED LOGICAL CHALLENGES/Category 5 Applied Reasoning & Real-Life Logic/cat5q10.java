//Print all palindromic words from a sentence.

import java.util.Scanner;

public class cat5q10 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        str = str.trim();
        if (str == null || str.isEmpty()) {
            System.out.println("String is null or empty");
        } else {
            for (String word : str.split("\\s+")) {
                if (ispalindromic(word)) {
                    System.out.println(word);
                }
            }
        }
    }

    private static boolean ispalindromic(String str) {
        str = str.toLowerCase();
        char ch[] = str.toCharArray();
        int left = 0;
        int right = ch.length - 1;
        boolean bool = true;
        while (left < right) {
            if (ch[left] != ch[right]) {
                return false;
            }
            left++;
            right--;
        }
        return bool;
    }
}
/*
explanation 
first we make the string then trim it then see if  is null or not and empty or not then in else we split sentence with space if(ispalindromic(word)) we check 
for that we call the function first we convert into tolowercase then we make the char array and left and right two pointer then we take each character and  see if left and right is same word or not if not then we stop loop and give false so the word is not palindromic and we did not print as well and if yes then we print the word
 */