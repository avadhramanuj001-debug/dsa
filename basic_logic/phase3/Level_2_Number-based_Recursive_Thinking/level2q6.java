//Convert a number to binary recursively

import java.util.Scanner;

public class level2q6 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n = Math.abs(n1);
        converter(n);
    }

    public static void converter(int n) {
        if (n / 2 == 0) {
            System.out.print(n);
            return;
        }
        int convet = n % 2;
        converter(n / 2);
        System.out.print(convet);

    }
}

// in void function we can call return as well it just does not give anything back but it will stop the function 
/*
explanation
in main the method we give the number and if the number is neg we use math.abs so it convert into pos 

then we call converter 

in that the base case is or say when it stop the recursion is when n /2 = 0 become 0 then we print the number and return

if not then start we convert = n % 2 because binary have base of 2 in this we get either 1 or 0 and then call the function again but this time we give n/2 so smaller number can come like that we do this 
can because we need in reverse order we call the function before and then we print so we can print in reverse order 
*/