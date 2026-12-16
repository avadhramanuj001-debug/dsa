//Create a new array containing squares of all numbers.
import java.util.Scanner;

public class level3q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3};
        int [] nin_arr = new int[arr.length];

        for (int idx = 0; idx < arr.length; idx++) {
              nin_arr[idx] = arr[idx] * arr[idx];
        }
        for (int idx = 0; idx < arr.length; idx++) {
             System.out.println(nin_arr[idx]);
        }
    }
}

/*
explanation 
first we make one array then we make the second array  then we make the loop form 0 to first array length

then in second_array[idx] = we store arr[idx] * arr[idx];
so second-array will have all the squares form the first array 
and then we print that 
  */