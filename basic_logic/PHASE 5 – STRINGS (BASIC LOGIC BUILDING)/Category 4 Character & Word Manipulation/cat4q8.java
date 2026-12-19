//Remove consecutive duplicate characters (e.g., “aaabb” → “ab”).
import java.util.Scanner;

public class cat4q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder();

        for (int idx = 0; idx < str.length(); idx++) {
          char ch = str.charAt(idx);
          if(idx == 0 || ch != str.charAt(idx-1)){
            sb.append(ch);
          }
        }
        System.out.println(sb);
    }
}

/*
explanation
first we make the string and string builder and then we run the loop 
from 0 to str.length() then we check the pervious character and if both are the same we do nothing and if both are not the same we append that in sb and only if idx == 0 we do not check the pervious character and it first because java read from left to right so if the first condition is true it will not look at after that so that why it does no create error or try to search 0-1 -1 in the index 
and the idx == 0 will true and if it is in second place then it will create error 
*/