//Check if a number is palindrome (121 → true).
import java.util.Scanner;

public class cat1q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
       int count = Count(n1);
        int value = Math.abs(n1);
        int n = 0;
        int rev = 0;
        n1 = Math.abs(n1);

        if (value >= 10) {
            int arr[] = new int[count];
            while (value > 0) {
                int digit = value % 10;
                arr[n] = digit;
                n++;
                value /= 10;
            }
            for (int i = 0; i < arr.length; i++) {
                rev = rev * 10 + arr[i];
            }
           if(n1 == rev){
            System.out.println("the number is palindrome" + rev);
           }else System.out.println("no palindrome");
        
        } else {
            System.out.println("this is the reverse number and this single value so it  will be palindrome " + value);

        }


   }


    public static int Count(int n) {
        int count = 0;
        int value = Math.abs(n);
        if (value >= 10) {
            while (value > 0) {
                int digit = value % 10;
                count++;
                value /= 10;
            }
        }
        return count;
    }
}

/*
explanation
the reverse we use in last question in this we just take that number and check it og if both match then it palindrome and if not then it not the palindrome  */