//Take day and month and check if it forms a valid calendar date (ignoring leap years)

import java.util.Calendar;
import java.util.Scanner;

public class level5q3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Calendar cal = Calendar.getInstance();
        cal.setLenient(false);

        System.out.println("entre the day of month (1-31):");
        int day = sc.nextInt();

        System.out.println("entre month (1-12):");
        int month = sc.nextInt();

        int year = 2026;

        try {
            cal.set( year,month - 1, day);
            // Note: Calendar months are 0-based (0 = January, 11 = December), so subtract 1
            
            int sday = cal.get(Calendar.DAY_OF_MONTH);
            
            int smonth = cal.get(Calendar.MONTH) + 1;// Add 1 back for display
            
            System.out.println("valid");
        } catch (Exception e) {
            System.out.println("invalid");
        }

    }
}
// it ok to check in google for the tools that you don;t use the much and too but know what the thing are done and how to it work 