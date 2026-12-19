//Print all words that start and end with the same letter.
import java.util.Scanner;

public class cat5q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for(String word : str.split("\\s+")){
            if(word.charAt(0) == word.charAt(word.length()-1)){
                System.out.println(word);
            }
        }
        
    }
}
/*
explanation
we take the string and take each word then see their first and last character if both are the same we print and else we do nothing  */