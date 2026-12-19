//Reverse the order of words in a sentence.
import java.util.Scanner;

public class cat3q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = sc.nextLine();
        String str2 = "";
       for(int i = n1.length()-1; i>=0; i--){
            char ch = n1.charAt(i);
            str2 += ch; 
        }
    
      for(String words: str2.split("\\s+")){
        System.out.print(reve(words) + " ");
      }
      System.out.println();
    }

    private static String reve(String str){
        String str2 = ""; 
        for(int i = str.length()-1; i>=0; i--){
            char ch = str.charAt(i);
            str2 += ch; 
        }
       return str2;
    } 
}
/*
explanation
first we take the string the reverse it with loop so all the pos of words also reverse but the letter are also reversed so then we take each words by the split("\\s+") and then reverse them so it give the og word but still in the reverse  pos so we get the reverse only word string  */