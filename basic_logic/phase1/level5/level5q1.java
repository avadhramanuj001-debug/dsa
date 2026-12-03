//Take coordinates (x, y) and check if the point lies on the X-axis, Y-axis, or at the origin.

import java.util.Scanner;

public class level5q1 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        
        if(x == 0 && y == 0){
            System.out.println("the point lies on the origin");
        }else if(x == 0 && y != 0){
            System.out.println(" the point lies on the y axis ");
        }else if(x != 0 && y == 0)System.out.println(" the point lies on the x axis");
        else System.out.println(" not on either axis or at the origin ");
    }
}
