//Count how many words have even length.
import java.util.Scanner;

public class cat5q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count = 0;
        for(String words : str.split("\\s+")){
                if(words.length() % 2 == 0){
                     count++;
                }
        }
         System.out.println("this many words have even length " + count);
     }
}

/*
explanation 
the word logic is the same we each word is string of it own so in if we see if the string length is even or not if it's is not even then we will print that count 

*/