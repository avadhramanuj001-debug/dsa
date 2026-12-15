//Convert a string to uppercase recursively
import java.util.Scanner;

public class level4q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = "Hi5!";

        upperchr(str, 0);
    }
    private  static  void upperchr(String str,int i){
        if(i == str.length()) return;
        Character chr = str.charAt(i);
        chr = Character.toUpperCase(chr);
        System.out.print(chr);
        upperchr(str,  i+1);
        }
}
/*
explanation 
we take string and 0 in main then 
in upperchr we do is 
the base case is the same i == become equal to the length of the string 
then we take one character each time convert into the uppercase then print and call again but only difference is i+1 so it will print the next character  */