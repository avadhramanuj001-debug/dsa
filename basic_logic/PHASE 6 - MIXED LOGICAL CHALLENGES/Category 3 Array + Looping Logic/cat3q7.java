//Merge two arrays into one.
import java.util.Scanner;

public class cat3q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1[] = {12,2,4,6,7};
        int n2[] = {2,4,4,9};
        int n3[] = new int[n1.length+n2.length];
        int n = 0;
        for (int  a : n1) {
            n3[n] = a;
            n++;
        }
        for(int a: n2){
            n3[n] = a;
            n++;
        }
        for(int a : n3){
            System.out.println(a);
        }
        
    }
}
/*
explanation
we take three array and and one n then we take all the elements of n1 and store in n3 and then we take the all element of array 2 and store them in n3 and for the counter we use n so after the first array we know how much array we have fill and where to start form the second array  */