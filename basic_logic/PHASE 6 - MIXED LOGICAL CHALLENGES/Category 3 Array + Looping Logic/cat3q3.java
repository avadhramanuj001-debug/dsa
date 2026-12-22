//Print all unique elements from an array
import java.util.Scanner;

public class cat3q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int arr[] = {12,44,8,7,0,75,23,23,3};
       for (int idx = 0; idx < arr.length; idx++) {
            for (int i = 0; i < arr.length; i++) {
                   if(arr[idx] == arr[i]){
                    count++;
                   }
            }
            if(count == 1) System.out.println(arr[idx]);
            count = 0;
       }
        
    }
}
/*
explanation
we take the array and count then run the loop and see how many times that array as appear in and if the count = 1 we print and if not the we do not print  */