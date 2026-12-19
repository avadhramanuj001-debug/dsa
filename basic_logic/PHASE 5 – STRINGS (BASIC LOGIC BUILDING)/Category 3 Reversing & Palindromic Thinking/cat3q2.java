//Reverse each word in a sentence.
import java.util.Scanner;

public class cat3q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        for(String word : n1.split("\\s+")){
            System.out.print(reverse(" " + word ));
        }
        System.out.println();

    }
   private static String reverse(String str){
     String str2 = ""; 
    for(int i = str.length()-1; i>=0; i--){
            char ch = str.charAt(i);
            str2 += ch; 
        }
       return  str2;
   } 
}

/*
explanation
first we take string the we make for each loop in that we use split("\\s+") so each word go only not the full string or character then we use reverse function and call that then give the word the function is form our previous question it give the reverse the word and give it back and we print the that it 
 */