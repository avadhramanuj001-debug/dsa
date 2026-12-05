//Print the reverse of a given number.
import java.util.Scanner;

public class level2q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int number  = sc.nextInt();
        int num  = number;
        int count = 0;
        int temp1 = num;
        while (num > 0) {
                int temp = num % 10;
                count++;
                num = num / 10;
            }
        
        //System.out.println(Count(num, count));
        //int count = Count(num, count); // to store the vaule into the main 
        int[] rev = new int[count];
        int pointer = 0;
        if(number == 0){
            System.out.println(" the reverse number for 0 is " + number);
        }
        else {
        while(temp1 > 0){
            int temp = temp1 % 10;
            rev[pointer] = temp;
            temp1 = temp1 / 10;
            pointer++;
        }
        for(int i=0; i<rev.length; i++){
            System.out.print(rev[i]);
        }
    }
    

    // public static int Count(int num, int count){
    // int tc = count; 
    //     while (num > 0) {
    //             int temp = num % 10;
    //             tc++;
    //             num = num / 10;
    //         }
         
    //         System.out.println(tc);
    //         return tc;
    //     }

}}
//there are other way to do this things but it need very strong dsa skill my method mostly brute force and there are other way to think just not what your pervioucs question give you 

// and for the function you need to store the return somewhere in the main that only you can use that and it's fucking annoying  like what brooo. 

// i am pissed right now that why i this much this fucking take me 2:30 hr with ai and all that is my result and other did it in less than 30 line bro 
