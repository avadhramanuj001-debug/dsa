//Compare two arrays — check if they contain the same elements (ignore order).

import java.util.Scanner;

public class level4q2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1[] =  {2,1,2};
        int n2[] =  {1,2,2};
        int count = 0;
        int count1 = 0;
        int n = 0;
        if(n1.length == n2.length){
        for (int idx = 0; idx < n1.length; idx++) {
            for (int j = 0; j < n1.length; j++) {
                if (n1[idx] == n1[j]) {
                    count++;
                }
                if (n1[idx] == n2[j]) {
                    count1++;
                }
            }
            if (count == count1) {
                n++;
            }
            count = 0;
            count1 = 0;
        }
        if(n == n1.length){
            System.out.println("equal");
        }else System.out.println("no equal");
    }else {
            System.out.println("it can't be equal becuase they don't have equal length ");
        }
    }
}

/*
Explanation:
First, we make two arrays and check that their lengths are equal.
If the lengths are different, the arrays cannot be equal.

We use two counters. The outer loop picks one element of n1 at a time.
The inner loop counts how many times that element appears in n1
and how many times it appears in n2.

If both counts are the same, we increase n by 1.
Then we reset both counts for the next element.

At the end, if n is equal to n1.length, every element passed the check,
so the arrays are equal. If not, they are not equal.
*/