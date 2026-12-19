//Check whether a string is a palindrome.
import java.util.Scanner;

public class cat4q4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String str2 = reverse(str);
        if (str.equals(str2)) {
            System.out.println("string is palindrome " + str);
        }else {
               System.out.println("string is not palindrome " + str);
        }
    }
    private static String reverse(String str){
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
first we make two string one is og and one we will reverse it then we compare both by .equals if true then print the it's palindrome and if not the it not a palindrome 

we use the function before in all the 3 question so it the same and here we are using the .equals so upper and lower letter will not the same if we want we can make the .equalsIgnoreCase thing and it will ignore */