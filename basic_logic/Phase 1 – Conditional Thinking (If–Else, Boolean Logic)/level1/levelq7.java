package basic_logic.phase1.level1;

//Take three numbers and print the largest.

import java.util.Scanner;

public class levelq7 {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);

    System.out.println("enter the firs number ");
    int n1 = sc.nextInt();
    System.out.println("enter the second number ");
    int n2 = sc.nextInt();
    System.out.println("enter the third number ");
    int n3 = sc.nextInt();

        if(n1 > n2 && n1 > n3){
            System.out.println(" the n1  largest " + n1);
        }else if(n2 > n3 && n2 > n1){
            System.out.println(" the second  number is largest  " + n2);
        }
        else if(n3 > n1 && n3 > n2) {
            System.out.println(" the third  number is largest " + n3);
        }
        else {
            System.out.println(" all the number are equal ");
        }
    sc.close();
    
} 
}
