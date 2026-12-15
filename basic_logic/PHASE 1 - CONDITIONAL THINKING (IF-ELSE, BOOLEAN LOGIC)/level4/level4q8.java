package basic_logic.phase1.level4;
//Take a weekday number (1–7) and determine if it is a weekday or weekend

import java.util.Scanner;

public class level4q8 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt();
        // i am taking 1 to 5 days as weekdays and 6,7 as weekends
        // 1 -> monday 7-> sunday
        if (day >= 1 && day <= 5) {
            System.out.println("weekday");
        } else if (day == 6 || day == 7) {
            System.out.println("weekend");
        } else {
            System.out.println(" in valid input");
        }
    }
}
