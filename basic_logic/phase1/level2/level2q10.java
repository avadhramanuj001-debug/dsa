//Take a month number (1–12) and print the number of days in that month (ignore leap years).
package basic_logic.phase1.level2;

public class level2q10 {

    public static void main(String args[]) {
        int month_as_num = 1;

        switch (month_as_num) {
            case 1:
                System.out.println("January - 31 days");
                break;
            case 2:
                System.out.println("February - 28 days");
                break;
            case 3:
                System.out.println("March - 31 days");
                break;
            case 4:
                System.out.println("April - 30 days");
                break;
            case 5:
                System.out.println("May - 31 days");
                break;
            case 6:
                System.out.println("June - 30 days");
                break;
            case 7:
                System.out.println("July - 31 days");
                break;
            case 8:
                System.out.println("August - 31 days");
                break;
            case 9:
                System.out.println("Sep - 30 days");
                break;
            case 10:
                System.out.println("Oct - 31 days");
                break;
            case 11:
                System.out.println("NOv - 30 days");
                break;
            case 12:
                System.out.println("dec - 31 days");
                break;
            default:
                throw new AssertionError("enter only into 1 to 12 other number are out of rang ");
        }
    }
}
// i don;t there two months have 31 days and that to one after another but i don;t know which one is it
