//Calculate the sum of first n even numbers recursively

import java.util.Scanner;

public class level2q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int number  = sc.nextInt();
        int sum = 0;
        int count = 0;
        System.out.println(sum_even(number , sum, 1, count));
    }

    private static int sum_even(int number , int sum, int n, int count){
        if(count == number){
             return sum;
       }
       else if(n % 2 == 0) {
        sum = sum + n;
        count ++;
    }
    n++;
    return sum_even(number, sum, n ,count);

    }
}

/*
explanation
first in main we give number and sum , count , n 
then in sum_even number the base condition is when count == number 
then we return sum
and then we check one more condition that is n % 2 == 0 even if yes 
the we change the sum and count+1 but if no then after this there is n++ so our n became the first n even number and after that return sum_even number each time we give number back as og then sum and n and count will be change only   */