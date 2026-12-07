// Print first n terms of an arithmetic progression (a, d).
import java.util.Scanner;

public class level3q9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the number till there you want to print like the n terms ");
        int  n1 = sc.nextInt();
        System.out.println(" the first term will be start from this number : ");
        int a = sc.nextInt();// first term 
        System.out.println(" the differnece is between value is this number ");
        int d = sc.nextInt();// the difference between to value 
        for(int i =1; i<=n1; i++){
            System.out.println(a);
            a = a+d;
        }
 
    }
}

// i think i need to read the question and then write dry code and then at last right the code 