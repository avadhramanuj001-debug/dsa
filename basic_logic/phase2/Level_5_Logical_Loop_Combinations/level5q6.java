//Print all numbers from 1–n whose binary representation has an even number of 1s

import java.util.Scanner;

public class level5q6 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        
        for (int i = 1; i <= n1; i++) {
            int count_for_one = 0;
        int count_for_zero = 0;
            int value = i;
            while (value > 0) {
                int v2 = value % 2;
                if (v2 == 1) {
                    count_for_one++;
                }
                if (v2 == 0) {
                    count_for_zero++;
                }
                value /= 2;
        }
        if (count_for_one % 2 == 0) {
                System.out.println(i);
            }
    }
}
}

/*
explanation
first we run this loop form 1 to n 
then inside the loop we run the next loop reason is to get the number form decimal to binary 
in that we run this loop binary is for base 2 so we do is % 2  
then  if v2 == 1 become one is count that in count for one ++ if not and if it 0 we d o count for zero ++ and then at end we use value  = value/2 so loop ends and also we get a new value to do the thing
the after the while loop we do is print the count for one is even we print that number if not the skip  
*/