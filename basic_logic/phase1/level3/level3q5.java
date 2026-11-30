//Check if a number is a multiple of 7 or ends with 7
package basic_logic.phase1.level3;

public class level3q5 {
   public static void main(String[] args) {
     int n1 = 123;
     if(n1 % 7 == 0 || n1%10 == 7 ){
        System.out.println("The number is a multiple of 7 or ends with 7");
   }
   else{
    System.out.println(" no the number is not a multiple of 7 or ends with 7");
   }  
}
}