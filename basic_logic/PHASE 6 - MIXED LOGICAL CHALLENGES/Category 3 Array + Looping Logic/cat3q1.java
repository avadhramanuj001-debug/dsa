//Find the maximum and minimum element in an array.
import java.util.Scanner;

public class cat3q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr [] = {1,2,3};
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int idx = 0; idx < arr.length; idx++) {
            if(arr[idx] > max ){
                max = arr[idx];
            }if(arr[idx] < min) min = arr[idx];
        }
        System.out.println("max" +max);
        System.out.println("min" +min);       
    }
}
/*
explanation
make array and take each element of it and compare with max and min and take if value is more then max take that as new max and if element < min that take that as new min  */