//Print Fibonacci series up to n terms recursively
import java.util.Scanner;

public class level1q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
       //System.out.println(fibonacci(5));
       printing_num(n1-1);

    }
    public static int fibonacci(int n){
         if (n <= 1) {
            return n;
        }
        return fibonacci(n-1) +fibonacci(n-2); 
    }
     

     public static void printing_num(int n){
    if( n <= 0 ){
        System.out.println( fibonacci(n));
    }else {
        printing_num(n-1);
        System.out.println( fibonacci(n));
    }
    }



}
/*
explanation 
the fibonacci logic is the same 
now for the printing we need the to print call this function and this call fibonacci instead for main so for each position we run it and give it back  the base condition is <= 0 then it call and get the return and here pos 1 is start for 0 so that why we are also staring form n-1 so that why 
and the printing is form the first question 1 

  */