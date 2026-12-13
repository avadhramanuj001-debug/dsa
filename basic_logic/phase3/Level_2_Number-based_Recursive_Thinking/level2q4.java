//Find product of digits of a number recursively.

import java.util.Scanner;

public class level2q4 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int product = 1;
        if (n1 == 0) {
            System.out.println("the product of digit is 0");
        } else {
            int n = Math.abs(n1);
            System.out.println("the product of digit is " + digit_prod(n, product));
        }
    }

    public static int digit_prod(int n, int product) {
        if (n <= 0) {
            return product;
        }
        int n1 = n % 10;
        product = product * n1;
        return digit_prod(n/10, product);
    }
}

/*
explanation
first in main we take the number 
if it is 0 we print the product of digit is 0 
else 
    first we make the number absolute then we call the function digit_prod

then in digit_prod
the base case is <= 0 then we return the product 
if not then
first we take n1 = n %  10 ; meaning we take the last digit and store them then we do is product = product * n1 and we store them in and return we call the function again will new value n/10 and new product 

*/