//Print pattern of numbers recursively (1 to n each row).
import java.util.Scanner;

public class level3q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        number(n1, 1);   
    }
    private static void oneline(int n){
        if(n == 0){
            return;
        }
        oneline(n-1);
        System.out.print(n);
    }

    private static void number(int n , int count){
        if(count > n){
            return;
        }
        oneline(n);
        System.out.println();
        number(n, count+1);
    }
}

/*
explanation 
in main method we call the number and send the n and count n is number of line and that many number should print in each line 

now the number call and the base case is when count that 1 become to > n then it will stop if not the fist it call oneline 

oneline take n base case is when n == 0 so it stop is not then it call again n - 1 then print n so it print 1 to n number in row and then stop this output show on oneline 
then number function 
after that one line function stop we come back to number and print one next line and call the number again just by increasing count + 1 go this again and again so it get this thing  */