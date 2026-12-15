//Print numbers in increasing and decreasing order in same function.
import java.util.Scanner;

public class level3q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        System.out.println();
        print(n1, 1);
    }
    private static void print(int n, int count){
        if(count > n) return;
        
        System.out.print(count);
        System.out.println();
        print(n, count+1);
        System.out.println();
        System.out.print(count);
    }
}
/*
explanation 
first in main method we take n = how many number or line we need to print 

then we call the print function 

then in print function 
the base case is when count > n we should stop 

and first we print count so it and then we call the function again but each time we print the count first so it will print the number going up and then after call we also print and that will be printed and show after count > n so it goes back to the function that call it so like that we will get the number coming  down form the up to down 
*/