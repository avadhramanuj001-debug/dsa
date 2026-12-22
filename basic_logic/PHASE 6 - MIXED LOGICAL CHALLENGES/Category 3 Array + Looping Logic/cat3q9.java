//Rotate an array by one position to the right.

public class cat3q9 {

    public static void main(String args[]) {
        int arr[] = {1, 2, 3, 4, 5};
        int temp = arr[arr.length - 1];
        int arr2[] = new int[arr.length];
        for (int idx = 0; idx < arr.length; idx++) {
            if (idx == arr.length-1) {
                arr2[0] = temp;
            } else {
                arr2[idx+1] = arr[idx];      
            }
        }
        for (int i : arr2) {
            System.out.println(i);
        }

    }
}
/*
explanation
first we take one array and then take it last element and store int temp and then make new array and then run the loop and we store the temp so for the right we store index+1 into array 2 and store  and when idx = arr.length then we store at arr[0] and store  the temp there
this what we do   */