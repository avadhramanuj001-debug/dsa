//Take time (hours and minutes) and print the smaller angle between the hour and minute hands
import java.util.Scanner;

public class level5q4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int hr = sc.nextInt();
        int min = sc.nextInt();

        //step 1: both hand position 
        // this for the hr angle 
        double temphr = hr * 30;System.out.println(temphr);
        double tempmin = min * 0.5;System.out.println(tempmin);
        double hrd = temphr + tempmin;
        System.out.println(hrd);
        double mind = min*6; // this for the min angle 
       System.out.println(mind);
        // step 2 : for the difference
        
        double semi_angle = 0;
        if(hrd == 0 && mind == 0){
            double final_angle = mind-hrd;
            System.out.println(" the final angle between hr and min is this zero " + final_angle);
        }

        else if(mind > hrd){
            System.out.println(" the second else if is run ");
             semi_angle = mind-hrd;
             System.out.println(semi_angle);
             
           
        }else if(hrd > mind){
            System.out.println(" the thrid  else if is run ");
           semi_angle =  hrd - mind;;
            System.out.println(semi_angle);
        }else if(hrd == mind){
           System.out.println(" anything will work ");
            semi_angle = mind-hrd;
           
        }
        else {
            System.out.println(" invalid input ");
        }
        System.out.println(semi_angle);
        
        //step 3 if the degree is > 180 then we will mins that form 360 and that left is our answer for this question 
        double final_degree= semi_angle;

        if(semi_angle > 180){
        double fd = 360-semi_angle;
        System.out.println(" the final angle is " + fd);
        }else {
             
             System.out.println(" this is the final degree between hr and min " + final_degree);
        }
        
    }
}
