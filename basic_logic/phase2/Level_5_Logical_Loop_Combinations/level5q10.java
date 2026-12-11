//Take 5 numbers as input. If the user enters 0, skip it using continue. At the end, print the sum of all non-zero numbers entered

import java.util.Scanner;

public class level5q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[5];
        for(int i = 0; i<arr.length; i++){
             arr[i] = sc.nextInt();
        }
        int sum = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == 0){
                continue;
            }else {
                sum = sum + arr[i];
            }
        }
        System.out.println(sum);
        
    }
}

/*
explanation 
the first loop is for adding the values in the array 
and the second one is for checking if it has 0 we skip and if non zero we add to the sum and sum = sum + i so 0 = 0 + i so in next iteration we can use i = i + new i so that how we can add those number directly without storing each number somewhere and adding them later  
 */