//Count how many uppercase and lowercase letters a string has.
import java.util.Scanner;

public class cat2q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        int count_upper = 0;
        int count_lower = 0;

        for (int i = 0; i < n1.length(); i++) {
            char ch = n1.charAt(i);
            if(Character.isLetter(ch)){
            if(ch >= 'a' && ch <= 'z'){
                count_lower++;
            }
            else{
                count_upper++;
            }
        }
        }
        System.out.println("upper " +count_upper);
        System.out.println("lower " +count_lower);
        
    }
}
/*
explanation
 first we take string then we make two int count and count 
 then we run the loop in that first we make we enter the charcter into ch 
 the first we check if it's letter or not if it then then check if that come  under  a to z if it the make the lower ++ and if not then upper ++
 and then print 
 */