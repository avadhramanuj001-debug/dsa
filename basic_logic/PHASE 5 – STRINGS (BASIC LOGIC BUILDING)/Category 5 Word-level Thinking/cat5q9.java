//Print the sentence in title case (first letter capital, rest lowercase).

import java.util.Scanner;

public class cat5q9 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        for (String words : str.split("\\s+")) {
            for (int idx = 0; idx < words.length(); idx++) {
                char ch = words.charAt(idx);
                if (idx == 0) {
                    ch = Character.toUpperCase(ch);
                    sb.append(ch);
                } else {
                    ch = Character.toLowerCase(ch);
                    sb.append(ch);
                }
            }
            System.out.print(sb + " ");
            sb.setLength(0);
        }

    }
}
/*
explanation is the same only difference is how is that we make the rest of the words in lowercase  */