//Find the sum of all elements in an array.
import java.util.Scanner;

public class level1q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1, 23 , 45, 67, 78};
        int sum = 0;
        for(int array : arr)
        {
            sum = sum + array ;
           
        }
        System.out.println(sum);
    }
}
/*
explanation
first we make array of the number we give 
then one sum = 0 
the we use for each loop that goes and check and all the array and how i do not know yet 

in that we do sum = sum + array 
and print it */