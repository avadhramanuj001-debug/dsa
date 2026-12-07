//Print all factors of a given number.
import java.util.Scanner;

public class level3q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int[] arr = new int[n1];
        int point = 0;
        for(int i=1; i<=n1; i++){
            if(n1 % i == 0){
                arr[point] = i;
                point++;
            }
        }
        System.out.println(" this are the factor of given number: ");
        for(int i =0; i<point; i++){
            System.out.print(" "+arr[i] + " ");
        }
    }
    
}
//sometimes all you need is a google search and our old question thinking 