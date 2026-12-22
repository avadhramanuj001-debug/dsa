//Take age inputs and count how many are adults, minors, seniors.
import java.util.Scanner;

public class cat5q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int age[] = new int[n];
        int minors = 0;
        int seniors = 0;
        int adults = 0;
        
        for(int i = 0; i<age.length; i++){
            age[i] = sc.nextInt();
        }

        for (int i = 0; i < age.length; i++) {
            if(age[i] < 18) minors++;
            else if(age[i] < 60) adults++;
            else if(age[i] >= 60) seniors++;
        }
        System.out.println("minors " + minors);     
        System.out.println("adults " + adults);     
        System.out.println("seniors "  + seniors);     
    }
}
/*
EXPLANATION
first we take the size of array and then enter the that many number and then run the loop if <18 minors and if < 60 then adults and if >= 60 the seniors 
 
*/