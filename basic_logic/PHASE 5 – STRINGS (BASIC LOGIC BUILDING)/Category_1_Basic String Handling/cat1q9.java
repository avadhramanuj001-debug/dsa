//Print the ASCII value of each character in a string.
import java.util.Scanner;

public class cat1q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
      

        for (int i = 0; i < str.length(); i++) {
            int  chr =  str.charAt(i);
                System.out.println(chr); 
        }   
    }
}
/*
explanation
first we take the string and run the loop 
in the loop each string character we take we print that but in int from if we use character then that character will be printed and if we take int from then there ascii value will be printed and it will tract uppercase and lowercase word differently */