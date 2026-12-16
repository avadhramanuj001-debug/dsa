//Reverse an array (without using built-in reverse)

public class level3q6 {
    public static void main(String args[]) {
        int arr[] = {12,23,4, 56,7,67,88,99};
        int array[] = new int[arr.length];
        for (int i=0; i<arr.length; i++) {
            array[i] = arr[arr.length-1-i];
        }

        for (int  one : array) {
            System.out.println(one);
        }
        
    }
}
/*
explanation
first we make the array name arr and in that we make all the array
 and then in new array with same length as our old array 
 
 when we run the loop form 0 to arr.length and in that we add arr last elements into the array first so that will make the new array reverse of our old array 
 and that we will print
 */