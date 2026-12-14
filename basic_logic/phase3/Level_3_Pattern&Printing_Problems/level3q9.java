//Print sum of series 1 + 2 + 3 + ... + n recursively and display each step.

import java.util.Scanner;

public class level3q9 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int sum = 0;
        sum_print(n1, sum, 1);
    }

    public static void sum_print(int n, int sum, int i) {
        if (i > n) {
            System.out.println("the final total is this "+sum);
            return;
        }
        int before_adding = sum;
        sum = sum + i;
        int after_adding = sum;
        System.out.println(" " + before_adding + " + " + i + " = " + after_adding);
        sum_print(n, sum, i + 1);
    }
}

/*
explanation 
in main method we have n  till here we did not print and sum = 0 and we call the sum print
in sum print we have base case is when our 1 go till n > then n we stop and print sum 

if not the we take sum and stor it in  before_adding and then do the sum = sum + i so this sum stored in sum and i change it again and again so it keep that thing going own then we store this new sum to after_adding and then print before_adding + i + after_adding so it give all the sum thing then call again till i become > then n 

*/