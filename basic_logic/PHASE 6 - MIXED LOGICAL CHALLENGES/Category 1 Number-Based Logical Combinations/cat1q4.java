//Print all Armstrong numbers between 1 and 1000

import java.util.ArrayList;

public class cat1q4 {

    public static void main(String args[]) {
        for (int i = 1; i < 1000; i++) {
            if (armstrong(i)) {
                System.out.println(i);
            }
        }
    }

    public static boolean armstrong(int n) {
        ArrayList<Integer> nums = new ArrayList<>();
        int value = Math.abs(n);
        int count = 0;
        double sum = 0;
        boolean bool = false;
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
                bool = true;
                System.out.println("number is an armstrong number " + n);
            } else {
                System.out.println("the number is not an armstrong number " + n);
            }
        } else {
            double n3 = Math.pow((double) n, (double) 1);
            if (n3 == n) {
                bool = true;
                System.out.println("number is an armstrong number " + n);
            } else {
                System.out.println("the number is not an armstrong number " + n);
            }
        }
        return bool;
    }
}
/*
explanation
this the same as last question we just make the function out of it and use it that it  */