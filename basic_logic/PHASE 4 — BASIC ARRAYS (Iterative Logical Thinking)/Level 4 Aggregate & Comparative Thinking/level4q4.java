//Find the common elements between two arrays.

public class level4q4 {

    public static void main(String args[]) {
        int arr[] = {0,5};
        int arr2[] = {5,0};
        int n = 0;
        int min = 0;
        boolean bool = false;
        if (arr.length > arr2.length) {
            min = arr2.length;
        } else {
            min = arr.length;
        }
        int arr3[] = new int[min];

        for (int idx = 0; idx < arr.length; idx++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr[idx] == arr2[j]) {
                    bool = false;
                    for (int k = 0; k < n; k++) {
                       if(arr[idx] == arr3[k]){
                            bool = true;
                       }
                    }
                    if (bool) {
                    } else {
                        arr3[n] = arr[idx];
                        n++;
                    }
                }
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr3[i]);
        }

    }
}
 

/*
Explanation:
We take two arrays. n starts at 0 and acts as the index for the third array.
min stores the length of the smaller array, and we use it as the size of the
third array, because the number of common elements can never be more than the
length of the smaller array.

Then we run two loops. The outer loop goes through the first array, and the
inner loop goes through the whole second array. If an element of the first
array is found in the second array, we check whether that value already exists
in the third array. If it does, we skip it and the loop continues. If it does
not, we store the value in the third array and increase n by one.

Finally, we print the first n elements of the third array.
*/


