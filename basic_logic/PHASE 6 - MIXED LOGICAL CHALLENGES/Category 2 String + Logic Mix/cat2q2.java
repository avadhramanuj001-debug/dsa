//Count vowels in each word of a sentence.
import java.util.Scanner;

public class cat2q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        String str = sc.nextLine();
        for(String word : str.split("\\s+")){
            for(char ch : word.toCharArray()){
                if(isvowel(ch)){
                    count++;
                }
            }
            System.out.println("in this word " +word +" this many vowels are there " +count);
            count = 0;
        }
        
    }
    public static boolean isvowel(char ch){
        ch = Character.toLowerCase(ch);
        char arr[] = {'a','e','i','o','u'};
        for (int idx = 0; idx < arr.length; idx++) {
            if(ch == arr[idx]) return true;
        }
       return  false;
    }
}
/*
explanation
first we take string  and count then take each word then in that word take each character and is if it vowel or not and if it is the make the count ++ and after the word end we rest the count  */