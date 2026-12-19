//Check if a number is an Armstrong number.

import java.util.ArrayList;
import java.util.Scanner;

public class catq3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> nums = new ArrayList<>();
        int value = Math.abs(n);
        int count = 0;
        double sum = 0;
        if (value >= 10) {
            while (value > 0) {
                int digit = value % 10;
                nums.add(digit);
                count++;
                value /= 10;
            }

            for (int n1 : nums) {
                double n3 = Math.pow((double) n1, (double) count);
                sum = sum + n3;
            }
            if (sum == n) {
                System.out.println("number is an armstrong number " + n);
            }else System.out.println("the number is not an armstrong number " + n);
        } else {
            double n3 = Math.pow((double) n, (double) 1);
            if (n3 == n) {
                System.out.println("number is an armstrong number " + n);
            }
            else System.out.println("the number is not an armstrong number " + n);
        }

    }
}

/*
explanation
first we take number and then make one array list then make the number abs so no neg number can be come then we take each digits and take the count as well then we get one more loop and in that we take power of it and base and the get the answer and the sum if it is equal to og number then it is Armstrong and if not the it 's not armstrong number '  */