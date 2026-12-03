//Print the sum of all odd numbers up to n

import java.util.Scanner;

public class level1q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int temp = 0;
        for(int i = 1; i<=n1; i++){
            if(i % 2 != 0){
                temp = i + temp;
            }

        } System.out.println( "the sum of all odd number up to this number is "+ n1 + "is this" + temp);
    }
}

// it's very simpler to the question 7 