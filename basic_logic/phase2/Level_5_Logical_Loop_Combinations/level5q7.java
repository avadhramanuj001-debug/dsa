//Print a pattern where each row i prints i*i
import java.util.Scanner;

public class level5q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        for (int i = 1; i <=n1; i++) {
            for(int j = 1; j<=i; j++){
                System.out.print(" " + i*i + " ");
            }
            System.out.println();
        }
        
    }
}

/*
explanation
first loop goes form 1 to n 
the inside that loop there is one more loop the goes for j=1 to j=i; and print in line i X i 
and only in one line 
for the next line or row 
in side the first loop the last line take the output for next number into new line or row    */