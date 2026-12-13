//Print digits of a number in words recursively (e.g., 123 → “one two three”)
import java.util.Scanner;

public class level2q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        digit_num(n1);
    }
    public static void  digit_num(int n) {
        if(n <= 9){
            printing(n);
            return;
        }
        int n1 = n % 10;
        digit_num(n/10);
        printing(n1);
    }

    public static void  printing(int n1) {
        switch (n1) {
            case 0:
                System.out.print("Zero ");
                break;
            case 1:
                System.out.print("One ");
                break;
            case 2:
                System.out.print("Two ");
                break;
            case 3:
                System.out.print("Three ");
                break;
            case 4:
                System.out.print("Four ");
                break;
            case 5:
                System.out.print("Five ");
                break;
            case 6:
                System.out.print("Six ");
                break;
            case 7:
                System.out.print("Seven ");
                break;
            case 8:
                System.out.print("Eight ");
                break;
            case 9:
                System.out.print("Nine ");
                break;
                default:
                throw new AssertionError();
        }
    }
}

/*
explanation
in this the most of thing are the same form previous question to get the digit only difference is that now we print that and for that we are using the switch code and for that we have this function and we get the number and for reverse it we call after we have called the function then we print so it comes in reverse    */