//Reverse an array in-place.

public class cat3q4 {
    public static void main(String args[]) {
        int arr[] = {1,2,3,4,5};
        int left = 0;
        int right = arr.length-1;
        while(left < right){
            int temp = arr[left];
            arr[left]  = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        for(int i : arr) System.out.println(i);
        
    }
}
/*
explanation
first we make the array and then left = 0 and right = arr.length-1;
then we  run the while(left < right ) then we swap the value of left and right and left++ and right-- and print the array after the loop   */