//Reverse words in a string if their length is even.
import java.util.Scanner;

public class cat2q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder();

        for(String words: str.split("\\s+") ){
            if(words.length() % 2 == 0){
               String str1 = new StringBuilder(words).reverse().toString();
               sb.append(" " +str1);
            }else {
                sb.append(" " +words);
            }
        }
        String str3 = sb.toString();
        
        System.out.println(str3.trim());
    }
}
/*
explanation
first we make the string and then if it;s words length is even we take the string and reverse it and append it sb 
then after the loop we make the into string and the trim and print it 


*/