//Take two dates (day and month) and determine which one comes first in the calendar.
import java.util.Calendar;
import java.util.Scanner;

public class level5q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println(" enter the first date ");
        System.out.println("entre the day of month (1-31):");
        int day = sc.nextInt();

        System.out.println("entre month (1-12):");
        int month = sc.nextInt();

        System.out.println(" enter the first date ");

        System.out.println("entre the day of month (1-31):");
        int day2 = sc.nextInt();

        System.out.println("entre month (1-12):");
        int month2 = sc.nextInt();
        

        int year = 2026;


        
        Calendar date1 = Calendar.getInstance();
        Calendar date2 = Calendar.getInstance();
       
        date1.setLenient(false);
        date2.setLenient(false);

        date1.set(year,month-1,day);
        date2.set(year,month2-1,day2);


        if(date1.before(date2)){
            System.out.println(" the date 1 is comes first ");
        }else {
            System.out.println(" the date 2 is comes first ");
        }
           
    }
}

// takeing some help if with google for this  search it what are all the calender function and see this and then ask how to use it that it 