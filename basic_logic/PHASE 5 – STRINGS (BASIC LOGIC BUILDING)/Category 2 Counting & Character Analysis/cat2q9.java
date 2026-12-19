//Print how many words start with a vowel in a sentence.
import java.util.Scanner;

public class cat2q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  str = "Apple is red and orange";
        int count = 0; 
        str = str.toLowerCase();
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(i != 0 && str.charAt(i-1) == ' '){
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ) count++;}
                else if(i == 0){
                    if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ) count++;
                }
        }
       System.out.println(count);
    }

}
/*
explanation
first we take the string and count and then convert the string into the lowercase 
then we run the loop form 0 to str.length then first we check if in that i != 0 and and before i-1 should be space and if both correct we check the character that should be vowel and if not the in else if we check i = 0 case and check if it's vowel  */