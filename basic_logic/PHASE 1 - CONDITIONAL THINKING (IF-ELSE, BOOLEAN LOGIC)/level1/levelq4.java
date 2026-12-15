package basic_logic.phase1.level1;

//Check if a number is divisible by both 3 and 5.

import java.util.Scanner;

public class levelq4 {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);

    System.out.print("enter the number");
    int number = sc.nextInt(); 

    if(number % 5 == 0 && number % 3 == 0){
      System.out.println("the number is divisble by 5 and 3 ");
    }else {
    System.out.println("not divisible by 5 and 3  ");
    }
    sc.close();
    }
}
