//Take n elements and print only those greater than a given value k
import java.util.Scanner;

public class level1q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt(); // this will be the size of array 
        int k = sc.nextInt();
        int arr[] = new int[n1];

        for(int i =0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i<arr.length; i++){
            if(arr[i] > k){
                System.out.println(arr[i]);
            }
        }
        
    }
}
/*
explanation 
first we take n1 this will be the size of array 
and then we take k = this value  anything greater then is will be print
and then we make the array 

and then we use for loop and take all array element form the user 

and then we take one more for loop in that we take if  arr[i] > k then we print if not then skip 
*/