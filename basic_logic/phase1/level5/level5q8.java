//Take an integer (1–9999) and check if the sum of its digits is greater than the product of its digits.

import java.util.Scanner;

public class level5q8 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int sum = 0;
        int pro = 0;

        if (n1 >= 1 && n1 <= 9 || n1 >= -9 && n1 <= -1) {
            System.out.println("no");
        } else if (n1 >= 10 && n1 <= 99 || n1 >= -99 && n1 <= -10) {
            int d2 = n1 / 10;
            int d3 = n1 % 10;
            sum = d2 + d3;
            pro = d2 * d3;
            if (sum > pro) {
                System.out.println("yes"); 
            }else {
                System.out.println("no");
            }
        } else if (n1 >= 100 && n1 <= 999 || n1 >= -999 && n1 <= -100) {
            int d1 = n1 / 100;
            int d2 = (n1 / 10) % 10;
            int d3 = n1 % 10;
            sum = d1 + d2 + d3;
            pro = d1 * d2 * d3;
            if (sum > pro) {
                System.out.println("yes"); 
            }else {
                System.out.println("no");
            }
        } else if (n1 >= 1000 && n1 <= 9999 || n1 >= -9999 && n1 <= -1000) {
            int d1 = n1 / 1000;
         
            int td1 = n1 - d1*1000;
         
            int d2 = td1 / 100;
          
            int d3 = (td1 / 10) % 10;
           
            int d4 = n1 % 10;
            
            sum = d1 + d2 + d3 + d4;
            pro = d1 * d2 * d3 * d4;
            if (sum > pro) {
                System.out.println("yes"); 
            }else {
                System.out.println("no");
            }
        } else {
            System.out.println(" something is wrong ");
        }
    }
}
// sometimes your own thinking is right then some ai model are try to think your get same smart 