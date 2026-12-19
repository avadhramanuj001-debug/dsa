//Print each word of a sentence on a new line
import java.util.Scanner;

public class cat5q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for(String words : str.split("\\s+")){
                 System.out.println(words);
        }
        
    }
}
/*
explanation
in this we use for each loop and in one word is substring of string and we make the split by space if it was some word and then space any number of the space we take that as one string and print it  */