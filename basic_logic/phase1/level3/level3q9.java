//Take two angles of a triangle and compute the third angle
package basic_logic.phase1.level3;

import java.util.Scanner;

public class level3q9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a1 = sc.nextInt();
        int a2 = sc.nextInt();
        sc.close();
        
        if(a1 + a2 < 180 && a1 > 0 && a2 > 0){
            System.out.println("the third angle is " + (180 - (a1 + a2)));
        }
        else{
            System.out.println("invalid input");

        }    
    }

}
// some time the answer are ok but optinoal answer are need to 