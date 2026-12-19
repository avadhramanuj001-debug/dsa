//Replace all spaces with ‘_’
import java.util.Scanner;

public class cat4q4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
         String str2 = "";
           for (int idx = 0; idx < str.length(); idx++) {
            char ch = str.charAt(idx);
            if (ch == ' ') {
                ch = '_';
                str2 += ch;
            }else {
                str2 += ch;
            }
        }
        System.out.println(str2);
    }
        
    }
/*
explanation
same as last question we make the two string and see where we find the space we replace with _ and append in str2 and then print str2 
*/