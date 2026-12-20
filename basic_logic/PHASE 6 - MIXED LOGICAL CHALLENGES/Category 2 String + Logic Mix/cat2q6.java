// Count words that start and end with the same letter
import java.util.Scanner;

public class cat2q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
       int count = 0;
       int total = 0;
        for(String words: str.split("\\s+")){
            if(words.charAt(0) == words.charAt(words.length()-1)) count++;
            if(count > 0){
                total += count;
            }
            count = 0;
        }
        System.out.println("this many words have staring and ending with the same letter " +total);
    }
}
/*
explanation
we make string and then in each words we see the first and end letter and then take the count and if count is more then 1 we store it in total and at the end after loop we print the total  */