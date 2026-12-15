package basic_logic.phase1.level1;

//Check if a given year is a leap year.

import java.util.Scanner;

public class levelq5 {
 public static void main(String args[]){
    Scanner sc = new Scanner(System.in);

    System.out.print("enter the days of year");
    int number = sc.nextInt(); 
    if(number == 366){
        System.out.println("it is leap year");
    }else{
        System.out.println("not leap year ");
    }
    sc.close();
 }   
}
