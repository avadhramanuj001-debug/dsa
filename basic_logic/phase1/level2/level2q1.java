//Take three sides and check if they form a valid triangle
package basic_logic.phase1.level2;

import java.util.Scanner;

public class level2q1 {

    public static void main(String args[]) {
        //to the check if triangle is valid or not check the two side cum should grate then one side 
        // a+b > c
        // a+c > b
        // b+c > a 

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the area of triangle in this ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        sc.close();

        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Valid triangle");
        } else {
            System.out.println("Invalid triangle");
        }

        //or check the angle first all should be grater then 0 and the sum of all three should be 180 or else invalid 
        //  System.out.println("enter the area of triangle in this ");
        //     int an = sc.nextInt();
        //     int bn = sc.nextInt();
        //     int cn = sc.nextInt();
        // if(an>0 && bn>0 && cn>0 && an+bn+cn == 180 ){
        //     System.out.println("this triangle is vaild ");
        // }else{
        //     System.out.println("invaild");
        // }

        // too foucs own the one side only neeed to think in border and alos in eage case as well 
        
    }
}
