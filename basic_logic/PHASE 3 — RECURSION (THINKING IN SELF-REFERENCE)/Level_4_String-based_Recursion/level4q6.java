//Remove all occurrences of a character from a string recursively
import java.util.Scanner;

public class level4q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = sc.nextLine();
         String str = "";
        remove_a(n1,str ,0);
    }

    private static  void remove_a(String n1,String str , int i){
        if(i == n1.length()){
            System.out.println(str);
            return;
        }
        Character chr = n1.charAt(i);
        if(chr == 'a'){}
        else {
        String sub = String.valueOf(chr);
        str += sub;}
        remove_a(n1, str, i+1);

    }
        
    }

/*
explanation
nothing change form the pervious question only difference we in first we replace now we are removing 
     */
