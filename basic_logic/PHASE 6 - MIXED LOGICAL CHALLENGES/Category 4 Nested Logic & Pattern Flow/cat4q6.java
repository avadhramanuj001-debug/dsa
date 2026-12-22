//Find all pairs of characters in a string that are the same (nested loop).
import java.util.Scanner;

public class cat4q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = "aaaa";
        char ch[] = n1.toCharArray();
        int count = 0;
        for (int idx = 0; idx < n1.length(); idx++) {
            char c = n1.charAt(idx);
                 for(int j =idx+1; j<ch.length; j++){
                   if(c == ch[j]){
                    System.out.println("this character  " + c + " and character index is " + idx  + " and pair second character we find it at this idx " + j);
                    count++;
                   }
                }
            }
             System.out.println(count);        
        }
    
    
    }

/*
explanation
first we make the string and then we take all the character into char array 
then we run the loop first we take the char in c and then we look frowned to see how many time this same character appears and each time it does we make the count ++ and if not the do nothing and each time we print the count  */