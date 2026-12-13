//Print a line of n stars recursively.
import java.util.Scanner;

public class level3q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        star(n1 , 1);   
    }
    private static void star(int n , int count){
        if(count > n ) return;
        System.out.print("*");
         star(n,count+1);
    }
}
/*
explanation 
in main method we give n = meaning this many star i need in one line 
then we call star function 
in that the base case is when count > n  we use this because it stop after 5 so 5 * can be print but if we use == only 4 print because 5 will stop and in that it will stop that why we are using 
>  now for the normal we just write print (*) we need to print in one line that why and after that we call the function again but this time count + 1 so next star will print each time only one * will print so it take more time when loop and count is for that so if 9 time then count should 10 then we will get nine star   */