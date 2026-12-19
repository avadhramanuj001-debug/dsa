//Count how many times a given character appears in a string
import java.util.Scanner;

public class cat2q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        char ch = sc.next().charAt(0);
        int appears = 0;

       for(char c : n1.toCharArray()){
        if(c == ch){
         appears++;
        }
       }
     System.out.println("this " + ch + " character appears this many time in string "+appears);
    
    }
}
/*
explanation
we take the string and ch form the user and int appears to count how many time character appears in the string 
then run the loop and if the character of the string matching to the character we give then we make the appears ++ and the print at the end  */