//Count vowels in a string recursively
import java.util.Scanner;

public class level4q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        count(str , 0 , 0);
    }
    private static void count(String str, int count, int i){
        if(i == str.length()){
            System.out.println("this many vowels in the string  " +count);
            return;
        }
        Character chr = str.charAt(i);
        if(chr == 'a' || chr == 'e' || chr == 'i' || chr == 'o' || chr == 'u'){
            count++;
        }
        count(str , count, i+1);

    }
}
/*
explanation 
first we ask for user for the string 
the make the function count in that we call string count and i 

then in count if (i == str.length()) we will stop 
and print the count and stop the function 

if not the then at the chr = str.charat(i) meaning take the character form the string at this position 
and then check if it is any vowel if yes count ++ if not then ok 
call the count again with old string count if change and i +1 so next position 
*/
