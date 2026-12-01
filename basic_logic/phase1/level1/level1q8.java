package basic_logic.phase1.level1;

//Take a temperature value and print “Cold”, “Warm”, or “Hot” using range conditions.

import java.util.Scanner;
public class level1q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         System.out.println("enter the temperature in celsius ");
        int n1 = sc.nextInt();

        if( n1 <= 10 || n1 <= 18){
          System.out.println(" the temp is cold");
        }
        else if( n1 >= 19 && n1 <= 29){
          System.out.println(" the temp is warm");
        }
        else{
          System.out.println(" the temp is hot");
        }
        sc.close();
        
    }
}
