//Calculate power of a number (xⁿ) using recursion

import java.util.Scanner;

public class level1q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the base ");
        int n1 = sc.nextInt();
        System.out.println(" enter the power ");
        int n2 = sc.nextInt();
        int product = n1;
        power(n1,n2, product);
    }

    public static void power(int base,  int power , int product){
        if(power <= 1){
            System.out.println(base);
        }
        else {
            base = base * product;
            power(base , power-1, product);
        }
    }
}

/*
explanation 
* in main method we pass base and power and product that did not change 

* then we  call the function if power < = 1 it print base if not then in     else part we do this multiple  base * product because product did not  change  base * base will change in next call it grow too fast the power so it will not give correct answer that why we have product that did not change so at the end each time we are doing normal in hand we number does not chnage but here it does that why we doing this why    */
