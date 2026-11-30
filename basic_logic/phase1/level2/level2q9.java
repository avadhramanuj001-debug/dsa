//Take a day number (1–7) and print the corresponding day name
package basic_logic.phase1.level2;

public class level2q9 {
public static  void main (String args[]){
     int day_as_num = 3;
     
     switch (day_as_num) {
         case 1:
            System.out.println("MONDAY");
             break;
        case 2:
            System.out.println("TuesDay");
             break;
        case 3:
            System.out.println("Wednesday");
             break;
        case 4:
            System.out.println("Thursday");
             break;
        case 5:
            System.out.println("Friday");
             break;
        case 6:
            System.out.println("Saturday");
             break;
        case 7:
            System.out.println("Sunday");
             break;
         default:
             throw new AssertionError("enter only into 1 to 7 other number are out of rang ");
     }
}
}
