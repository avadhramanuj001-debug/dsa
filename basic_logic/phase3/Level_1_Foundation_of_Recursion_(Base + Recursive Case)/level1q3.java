//Print only even numbers from 1 to n recursively
import java.util.Scanner;

public class level1q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        even_num(n1);
    }
    public static void even_num(int n1){
         if(n1 == 1) {
         }
         else {
            even_num(n1- 1);
            if(n1 % 2 == 0) System.out.println(n1);
         }
    }
}

/*
explanation
we take the number in main method using n  and we call even num

then in even num function we first go till the 1 using the base case then will returning and print we use if conditione to so only print even number 
*/