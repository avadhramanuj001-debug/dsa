package basic_logic.phase1.level1;

// Take a number and print whether it’s positive, negative, or zero.
import  java.util.Scanner;

public class level1q1 {
  
 public static void main(String[] args){

    Scanner sc = new Scanner(System.in);

    System.out.print("enter the number");
    int number = sc.nextInt();

    if(number > 0){
        System.out.println("the number positive");
    }
    else if(number < 0){
        System.out.println("the number negative");
    }
    else if (number == 0){
        System.out.println("the number zero");
    }
    else {
        System.out.println("the number is invalid ");
    }
    sc.close();
}
}