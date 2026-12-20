//Find the word with maximum vowels in a sentence.
import java.util.Scanner;

public class cat2q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int max = 0;
        int count = 0;
        String str2 = "";
        for(String words : str.split("\\s+")){
             for(char ch: words.toCharArray()){
                    if(isvowel(ch)){
                        count++;
                    }
             }
             if(max <= count){
                 max = count;
                 str2 = words;
             }
             count = 0;
        }
        System.out.println("the word with maximum vowels in a sentence "+str2);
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
max and count and str2 and str we make them and then we take each word from the string and then take each character out of it and then see if it vowel oe not if it then we make the count and if not then we did not not make the count and then we see the if it is bigger then our max if it max = count and we store the string and after that at the end we print the string 


*/