//Merge two arrays into a third array

public class level4q3 {

    public static void main(String args[]) {

        int arr1[] = {1, 2, 3, 4};
        int arr2[] = {5, 6, 7};
       int n = arr1.length+arr2.length;
        int arr3[] = new int[n];

        int count = 0;
        for (int idx = 0; idx < arr1.length; idx++) {
            arr3[idx] = arr1[idx];
            count++;
        }
        int y = 0;
        for (int i = count; i < arr3.length; i++) {
            arr3[i] = arr2[y];
            y++;
        }

        for (int one : arr3) {
            System.out.println(one);
        }

    }
}
