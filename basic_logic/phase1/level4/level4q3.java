//Take three numbers and print the median value (neither maximum nor minimum).
package basic_logic.phase1.level4;

import java.util.Scanner;

public class level4q3 {

    public static int  Largest(int n1, int n2, int n3 , int largest ) {
        if (n1 > n2 && n1 > n3) {
             int g = n1;
             largest = g;
        } else if (n2 > n1 && n2 > n3) {
       
            int  g = n2;
            largest = g;
        } else {
            int   g = n3;
            largest = g;
        }
       return largest;
        
    }

    public static int  Smallest(int n1, int n2, int n3 , int smallest ) {
        if (n1 < n2 && n1 < n3) {
            
            int s = n1;
            smallest = s;
        } else if (n2 < n1 && n2 < n3) {
           
            int s = n2;
            smallest = s;
        } else {
            int s = n3;
            smallest = s;
        }
        return smallest;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 =  sc.nextInt();
        int n3 =  sc.nextInt();
        int largest = 0;
        int smallest = 0;
        
        largest = Largest(n1, n2, n3, largest);
        smallest = Smallest(n1, n2, n3 , smallest);
       
        
        if(n1 == n2 && n2 == n3 && n1 == n3){
            System.out.println(" are you dumb if all are the same the median will be the pick any one   " +n3);
        }else if(n1 == n2 || n1 == n3 ){
            System.out.println("your the reason they write do not eat in the shampoo median " +n1);
        }else if(n2 == n3)
        {
             System.out.println("your the reason they write do not eat in the shampoo median " +n2);
        }
        else {
        int median = (n1 + n2 + n3) - (largest + smallest);
        System.out.println("Median value is: " + median);
        }
        
        
    }
}
    
// it can be simplear but no i don't think that way now i am stuck with this output 