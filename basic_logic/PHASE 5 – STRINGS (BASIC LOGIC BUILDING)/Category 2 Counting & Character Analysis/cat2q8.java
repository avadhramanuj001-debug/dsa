//Count how many substrings start and end with the same character (simple logic).
import java.util.Scanner;

public class cat2q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count = 0;
        for (int idx = 0; idx < str.length(); idx++) {
            for(int i=idx; i<str.length(); i++){
                if(str.charAt(idx) == str.charAt(i)){
                    count++;
                }
            }    
        }
        System.out.println(count);       
    }
}
/*
explanation
first we take string and count 
then we run the outer loop that goes from 0 to str.length 
and the inner loop run from idx to str.length 
and we check and if found similar we make the count++ and if not then no 
  */