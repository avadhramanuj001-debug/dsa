//Reverse a string using recursion
import java.util.Scanner;

public class level4q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = "the angle of hell ";
        String sub2 = ""; 
        
        
        //  for(int i = n1.length()-1; i>=0; i--){
        //       chr = n1.charAt(i);
        //        sub = String.valueOf(chr);
        //       sub2 += sub;
        //  }
        //  System.out.println(sub2);
         int i = n1.length()-1;
         reverse_String(n1, sub2, i);
    }
   private static void reverse_String(String n1, String sub2, int i){
    if(sub2.length() == n1.length()) {System.out.println(sub2); return;}
     Character chr = n1.charAt(i);
     String sub1 = String.valueOf(chr);
     sub2 += sub1;
     reverse_String(n1, sub2, i-1);
   }

}

/*
explanation
first in main method we give two string one normal and one empty in that we will store the reverse string   then we also got the i = n1.length()  so we get the length() that and index start form zero that why we mins -1 for this 
then we call the reverse_string function with n1, sub2 ,i 

now the base case is when both string have equal length there we stop and print the sub2 and stop the function 

if not then we take character chr and store last value by using charAt(i) is get as the character at this point and our i last index of that string 
then we convert the char into string 
then add that string into sub2 
and call again with same n1 and new sub2 and i -1 to get the second last character */