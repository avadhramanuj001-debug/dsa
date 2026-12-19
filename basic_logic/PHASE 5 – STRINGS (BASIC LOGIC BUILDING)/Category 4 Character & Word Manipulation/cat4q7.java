//Keep only the first occurrence of each character
import java.util.Scanner;

public class cat4q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(sb.indexOf(String.valueOf(ch)) == -1) sb.append(ch);

        }
        System.out.println(sb);
        
    }
}

/*
explanation
this is the same as 6th question just the approach is different in this we make the string sb and the in that indexof used for searching and in that string.valueof(ch) take the character and convert into the string and then indexof search inside the builder if it found then it will not print and if it does not found then it will  print 
   */