//Count how many even digits a number contains.
import java.util.Scanner;

public class cat1q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int value = Math.abs(n1);
        int count = 0;

        if(value >= 10){
            while(value > 0){
                int digit = value % 10;
                value /= 10;
                if(digit % 2 == 0){
                    count++;
                }
            }
            System.out.println(count);
        }
        else {
            if(value % 2 == 0){
                count++;
            }
            System.out.println(count);
        }
    }
}
/*
explanation
we take n form user then run the loop if value >= 10 and the take one digit at time and if it even or not if it then make the count ++ and if not the do nothing  */