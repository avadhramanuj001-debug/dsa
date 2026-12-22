//Count how many times a coin lands on heads/tails (use random)

import java.util.Random;
import java.util.Scanner;

public class cat5q5 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();//how many times we will flip the coin
        Random random = new Random();

        int head = 0; // true if true then head is come 
        int tail = 0; // false if false then tail is come 
        for (int i = 1; i <= n1; i++) {
            boolean bool = random.nextBoolean();
            if (bool) {
                head++;
            } else {
                tail++;
            }
        }
        System.out.println("head " + head);
        System.out.println("tail " + tail);
    }

}
/*
explanation 
first we take how many times we will flip the coin
then for counting head and tail 
the we run the loop for n1 times
in that bool = gets random true or false 
and we take that if true make head++  
and we take that if false  make tail++ 
and then print it 
*/