//Find the smallest and largest digit in a given number.

import java.util.Scanner;

public class level5q5 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int value = n1;
        int max = 0;
        int min = n1;

        while (value > 0) {
            int v2 = value % 10;
            if (v2 > max) {
                max = v2;
            }
            if (v2 < min) {
                min = v2;
            }
            value /= 10;
        }
        System.out.println("the largest number is " + max);
        System.out.println(" the smallest number is " + min);
    }
}


//some time you need to both the conditions
/*
explanation 
first we have max = 0 and min = n1  now we run the while value  > 0 
first the last digit we take then we check if it bigger  and smaller  so first number will be biggest and smallest 
then after that with each number getting there turn we can see who is bigger and smaller 
and at the end we will have largest and smallest number 
for the we have this two condition and at the end we make the value / 10 so loop end 
*/
