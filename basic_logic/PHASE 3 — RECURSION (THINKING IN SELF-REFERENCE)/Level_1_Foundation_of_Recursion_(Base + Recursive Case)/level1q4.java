//Print only odd numbers from 1 to n recursively
import java.util.Scanner;

public class level1q4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = 7;
        odd_num(n1);
    }
    public static void odd_num(int n) {
        if(n == 1){if(n % 2 != 0) System.out.println(n);}
        else {
            odd_num(n-1);
            if(n % 2 != 0) System.out.println(n);
        }
    }
}

/*
explanation
first the in main method we take n1 and give it the odd num function 

then  in odd num function first we do it the 1 and then will printing we ask if number is odd or  not if yes then print other wise it will skip  */