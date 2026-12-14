//Print pattern of numbers recursively (1 to n each row).
import java.util.Scanner;

public class level3q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        number(n1, 1);   
    }
    private static void number(int n , int count){
        if(count > n) return;
        System.out.println();
        System.out.print(count);
        number(n, count+1);
    }
}