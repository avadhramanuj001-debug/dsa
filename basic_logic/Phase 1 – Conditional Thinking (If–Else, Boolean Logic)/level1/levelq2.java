package basic_logic.phase1.level1;

//Check if a number is even or odd.

import java.util.Scanner;

public class levelq2 {
  public static  void main(String args[]){

    Scanner sc = new Scanner(System.in);

    System.out.println("enter the number");
    int number = sc.nextInt();
    
    if(number % 2 == 0){
     System.out.println("the number is even");
    }
   else if (number % 2 != 0){
   System.out.println("the number is odd");
   }
   else {
  System.out.println("invaild number");
   }

   sc.close();
  }  
}
