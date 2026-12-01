//Check whether a number is a perfect square (without using the square root function).
package basic_logic.phase1.level3;

import java.util.Scanner;
public class level3q10 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       int num = sc.nextInt();
        sc.close();

       if(num == 0){
        System.out.println("Yes");
       }
       else if(num < 0){
        System.out.println("no");
       }else {
       for(int i=1; i<=num; i++){
        int j = i*i;
        if(j==num){
            System.out.println("Yes");
            break;
        }
        else if(j>num){
            System.out.println("No");
            break;
        }
       }
    }
// some time looking is too bad as well when trying use with no internet so you did not get the answer direcly   

    }
}
