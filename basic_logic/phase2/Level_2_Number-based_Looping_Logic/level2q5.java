//Check if a number is an Armstrong number.

import java.util.Scanner;

public class level2q5 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int count = 0;
        int num = n1;
        while (num > 0) {
            int temp = num % 10;
            num = num / 10;
            count++;
        }
        int temp = n1;
        double sum = 0;
        while (temp > 0) {
            int temp2 = temp % 10;
            double temp3 = Math.pow(temp2, count);
            sum = sum + temp3;
            temp = temp / 10;
        }
        if (n1 == sum) {
            System.out.println(" the given number is as  Armstrong number " + n1);
        }else {
            System.out.println(" the given number is not   Armstrong number ");
        }
    }
}
// some time your old and new can be help you to make new thing little bit eassy or maybe hard till you did not show the answer by others are for the answer repo it self which wil some how will be shorter and make you think why i did not think in this way 