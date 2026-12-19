//Count how many words contain the letter ‘a’
import java.util.Scanner;

public class cat5q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count = 0;
        for(String word : str.split("\\s+")){
            boolean bool = false;
            for(char ch : word.toCharArray()){
                if(ch == 'a'){
                    bool = true;
                }
            }
            if(bool){
                count++;
            }
        }
        System.out.println("this many words contain the letter a " + count);
    }
}

/*
explanation
the loop is the same before that we make the bool = false and then we check each one character to that word and see if it contain a or not if it contain the a then make it bool = true; and if not then do nothing 
and the if bool is true make the count goes + after coming from the inner loop that is  */