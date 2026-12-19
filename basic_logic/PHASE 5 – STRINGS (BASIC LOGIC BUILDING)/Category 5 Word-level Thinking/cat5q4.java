//Find the shortest word in a sentence
import java.util.Scanner;

public class cat5q4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int min = Integer.MAX_VALUE;
        String str2 = "";
        for (String words : str.split("\\s+")) {
           if(min  >  words.length()){
               min = words.length(); 
               str2 = words;
           }
        }
           System.out.println(" this is the longest word in that sentence " + str2);
    
    }
}

/*
explanation
same as the last one only difference is that here we are find the smallest words 
  */