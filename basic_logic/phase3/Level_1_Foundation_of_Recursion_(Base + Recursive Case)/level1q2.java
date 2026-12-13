//Print numbers from n down to 1 using recursion
import java.util.Scanner;

public class level1q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        rev(n1);
    }
    public static void rev(int n) {
        if(n == 1) System.out.println(n);
        else {
            System.out.println(n);
            rev(n-1);
        }
    }
}

/*
explanation
we take n form the user 
then call the function 
in that for reverse  the base case is the same n == 1 but for the reverse code we do is we print the first and then write the function or call function again for it print in the reverse order .

 */