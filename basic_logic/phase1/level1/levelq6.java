package basic_logic.phase1.level1;

//Take two numbers and print the larger one.

import java.util.Scanner;
public class levelq6 {
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);

    System.out.println("enter the firs number ");
    int n1 = sc.nextInt();
    System.out.println("enter the second number ");
    int n2 = sc.nextInt();

    if(n1 >= n2){
        System.out.println(" the n1  larger " + n1);
    }else
        System.out.println(" the secodn number is largers " + n2);
    sc.close();
}    
}
