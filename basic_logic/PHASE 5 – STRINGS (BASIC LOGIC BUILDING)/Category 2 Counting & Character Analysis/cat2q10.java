//Count how many words end with ‘s’.
import java.util.Scanner;

public class cat2q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if(i != str.length()-1 && str.charAt(i+1) == ' ' && str.charAt(i) == 's' ){
                count++;
            }else if(i  == str.length()-1 && str.charAt(i) == 's') count++;
        }
        System.out.println(count);
    }
}
/*
explanation
first we make the string and count 
then run the loop and check three thing the i should be the last character and i + 1 should be space and that letter is self should be s then only make count++ and for the last character check again character should be s then make count++ if not then nothing  */