//Check if the array is sorted in ascending order.

public class level5q1 {

    public static void main(String args[]) {
        int arr[] = {1, 2, 8, 4, 5, 6};
        boolean bool = false;

        if (arr.length >= 2) {
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] <= arr[i + 1]) {
                    bool = true;
                } else {
                    bool = false;
                    break;
                }
            }
            if (bool) {
                System.out.println("yes ascending order "); 
            }else {
                System.out.println(" it not in ascending order ");
            }
        }
        else {
         System.out.println("yes ascending order");
        }
    }
}
/*
explanation 
first we make the array then bool = false then we check if (arr.length >= 2) we go in else the r ewe run the loop and check the element to each other like arr[i] <= arr[i+1] meaning each number once that should be smaller should be first and larger should after that if not then it not in ascending order if it we make the bool = true when it is in ascending order and else false then run the loop  till all elements are cover and if it find it not even onces true and goes else first we make the bool = false and break into the loop and  then after loop we run if and  else and by using bool and then if other if < 2 then go directly to else and print it ascending order 
 */