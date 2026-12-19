//Find the longest word in a sentence.

import java.util.Scanner;

public class cat5q3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int max = 0;
        String str2 = "";
        for (String words : str.split("\\s+")) {
           if(max < words.length()){
               max = words.length(); 
               str2 = words;
           }
        }
           System.out.println(" this is the longest word in that sentence " + str2);
    
    }
}
/*
explanation
first we take the string and then max and second string 
the run the for loop and check if the given word length is bigger then our or not if not then continue and if it 's then we make the max = words.length() and store word in string and after the loop print it ' */
