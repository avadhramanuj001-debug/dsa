// Print the second half of the string in reverse.
import java.util.Scanner;

public class cat3q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  str = sc.nextLine();
        int n = str.length()/2;

              for(int i = str.length()-1; i>=n; i--){
                char ch = str.charAt(i);
                System.out.print(ch);
              }
    }
   
    }
/*
explanation
first we take the string then see it take there middle length / 2 and store in n 
then run the loop that goes form str.length()-1 to middle part and take character and print them in reverse order  */

 