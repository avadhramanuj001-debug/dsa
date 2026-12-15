//Find the index of the maximum element.

public class level1q8 {

    public static void main(String args[]) {
        int arr[] = {12, 34, 56, 89, 0};
        int max = arr[0];
        int n = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                n = i;
                max = arr[i];
            }
        }
        System.out.println("this is the position/index  of the maximum element " + n);

    }
}
/*
explanation 
first we take the array then we take max = arr[0] as max and then int n = 0 
then we take the for loop and in that we run form 0 to arr.length 
and in that we take if(arr[i] > max) n = i this will give you index and we also update max as well
element n 
 */
