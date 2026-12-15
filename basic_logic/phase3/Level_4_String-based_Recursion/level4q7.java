// Print all characters of a string one by one recursively
import java.util.Scanner;

public class level4q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = sc.nextLine();
        charonly(n1, 0);

    }
    private static void charonly(String n1 , int i){
        if(i == n1.length()) return; 
        Character chr = n1.charAt(i);
        System.out.println(chr);
        charonly(n1, i+1);
    }
}

/*
explanation 
first in main method we take n1 as string 
then call charonly 
in that we only pass string and i 

then if i == n1.length()  we stop 
and if not then we take new variable character chr = in that we store the character form the string then print 
and the call again with i +1 so we can print all the character form the string */