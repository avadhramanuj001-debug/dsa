package basic_logic.phase1.level4;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class level4q4 {
    public static void main(String args[]){
       Scanner sc = new Scanner(System.in);
        DateTimeFormatter ti = DateTimeFormatter.ofPattern("HH:MM");
        int hr  = sc.nextInt();
        int min = sc.nextInt();
        LocalTime lt = LocalTime.of(hr,min);

        if(hr == 00 && min == 00 || hr <=11 && min<=59){
            System.out.println("AM");
        }else{
            System.out.println("PM");
        }

    }
}
