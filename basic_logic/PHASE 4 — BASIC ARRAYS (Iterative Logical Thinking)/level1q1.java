//Input n and take n integers into an array; print them.
import java.util.Scanner;

public class level1q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<arr.length; i++){
             System.out.println(arr[i]);
        }
      sc.close();
    }
}

/*
explanation 
first we take n so that many array we will store into i mean the size of array 

the we make the array of that size 
the by using for loop we take the arr input 
and then print those array 

if i = 0 then i<arr.length  because index start form 0 so it will go till last because of length it start form 1 and give the data so that will create some mistake in future as well  */