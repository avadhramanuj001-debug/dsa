//Count how many numbers are divisible by 3 and 5 both.

public class level2q9 {
    public static void main(String args[]) {
        int arr[] = {22 , 45, 67, 90, 56,67,54,32,12};
        int  count  = 0;
       
        for(int i = 0 ; i<arr.length; i++){
            if(arr[i]  % 3 == 0 && arr[i] % 5 == 0 ) count++;
        }
         System.out.println("Divisible by both 3 and 5 = " + count);
    }
}
/*
explanation 
first we take the array then we make one variable count = 0  and also in the for loop if number divisible bt 3 and 5 we will make count++ and after the loop we print the count 
 */