//Find the maximum element in an array.
import java.util.Scanner;

public class level1q4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {0, -3 , 89, 55};
         
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("this the maximum number " + max);
    }
}
/*
explanation
we take the array 
and make variable max = arr[0] because if the entire array is -mins number then it will work and give the right and normally also gives the right answer 
then run the loop in that if condition is that the number or element is greater then max or not if yes we change the max and no then keep that only 

and outside the loop we print that  this is the maximum number of this array 
 */