//Take three numbers and check if they are in geometric progression.
import java.util.Scanner;

public class level5q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double n3 = sc.nextDouble();
        
        double n4 = 0;
        double n5 = 0;
        if(n1 == 0 || n2 == 0 || n3 == 0){
            System.out.println(" zero number is not allowed");
        }else{
          n4 = n2/n1;
          n5 = n3/n2;
          if(n4 == n5){// only 0 is excluded, and every other real number -mins  s completely allowed
            System.out.println(" it gp");
          }else{
            System.out.println(" not gp ");
          }          
        }  
    }
}
// read and do it slowly when you think you know what are you doing 