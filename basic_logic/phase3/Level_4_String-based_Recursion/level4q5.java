//Replace all occurrences of a character (say ‘a’ → ‘x’) recursively
import java.util.Scanner;

public class level4q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = sc.nextLine(); 
        String str = "";
        replace_a(n1,str ,0);
    }

    private static  void replace_a(String n1,String str , int i){
        if(i == n1.length()){
            System.out.println(str);
            return;
        }
        Character chr = n1.charAt(i);
        if(chr == 'a'){
            chr  = 'x';
        }
        String sub = String.valueOf(chr);
        str += sub;
        replace_a(n1, str, i+1);

    }
}
/*
explanation 
first in main we have two string one is for user to enter the string and one is empty 
then we call the replace_a function and in that we call n1 , str and , i that is 0 

then we call replace_a 
and in that base case if (i == n1.length() ) then we stop and print the string 
and 
if not then we make one character chr in that we take character form the string og n1 and stored in chr 
then if that chr == ' a ' then we replace with x and if not then nothing 
and then that chr we will convert string  and stored in string sub  then 
we add the sub string into the str and then call again but each time with i +1 so we reach at the base condition and also each time we get the different character   */