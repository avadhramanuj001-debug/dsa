//FFind the average of array elements
import java.util.Scanner;

public class level1q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1, 2};
        double sum = 0;
        double count = 0;
        for(int onee : arr)
        {
            sum = sum + onee ;
            count++;  
        }
        System.out.println("this are average  " + sum/count);
    }
}
/*
explanation
first we make array of the number we give 
then one sum = 0 
the we use for each loop that that goes into array and hold that element one by one it can't go back or do anything else but it only work when the element or thing or work we want need only one element at time 
in that we do sum = sum + onee  
and we also count how many elements we have 

and then we do is get the sum/count and that is our avg 
and print it */