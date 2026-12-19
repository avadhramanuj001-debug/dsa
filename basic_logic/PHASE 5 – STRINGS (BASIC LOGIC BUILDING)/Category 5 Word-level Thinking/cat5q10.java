//Remove extra spaces between words (normalize spacing)
import java.util.Scanner;

public class cat5q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        
        for(String words: str.trim().split("\\s+")){
            sb.append(words);
            sb.append(" ");
        }
      String str2 = sb.toString();
      str2 = str2.trim();
      System.out.println(str2);
    }
}
/*
explanation
first we make the string then split by words and store in the sb.append and also with one space 

and then after the loop make string builder to string and then trim the string and the print */
