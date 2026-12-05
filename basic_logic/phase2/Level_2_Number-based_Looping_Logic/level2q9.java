//Print Fibonacci series up to n terms

import java.util.Scanner;

public class level2q9 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int temp = 0;
        int s1 = 0;
        int s2 = 1;

        for (int i = 0; i < n1; i++) {
            System.out.println(s1);
            temp = s1 + s2;
            s1 = s2;
            s2 = temp;    
        }
    }
}
// it does kind of look like what we have do before but still it hard to do it again without looking for help in this i can say it like 5th or 6th time i doing this same problem in 4 year and this is the first time i did it with out help maybe i do come long way 
