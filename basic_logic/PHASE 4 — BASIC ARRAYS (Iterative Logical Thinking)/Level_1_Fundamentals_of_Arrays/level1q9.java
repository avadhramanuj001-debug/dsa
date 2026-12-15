//Find the index of the minimum element.

public class level1q9 {
    public static void main(String args[]) {
        int arr[] = {12, 34, 56, 89, 0};
        int min = arr[0];
        int n = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                n = i;
                min = arr[i];
            }
        }
        System.out.println("this is the position/index  of the minimus element " + n);
    }
}
/*
explanation 
same as 8th question only difference is that now it work for min  */

