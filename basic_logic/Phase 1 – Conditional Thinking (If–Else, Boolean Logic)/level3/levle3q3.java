//     Take a 4-digit number and check if the first and last digits are equal.
 package basic_logic.phase1.level3;

import java.util.Scanner;

 public class levle3q3 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int mv = sc.nextInt();
     sc.close();
     int mv_first_d = mv/1000;
     int mv_last_d = mv % 10;

     if(mv_first_d == mv_last_d){
        System.out.println("first and last  digit are equal ");
     }else{
        System.out.println(" not equal ");
     }
 } 


}
