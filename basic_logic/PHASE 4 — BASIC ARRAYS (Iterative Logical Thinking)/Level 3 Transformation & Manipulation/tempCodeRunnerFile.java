
public class level3q7 {

    public static void main(String args[]) {
        int arr[] = {1, 2, 3};
        int temp = arr[arr.length - 1];
        System.out.println(temp);
        for (int idx = 0; idx < arr.length; idx++) {
            if (idx == 0) {
                arr[idx] = arr[arr.length - 1];
            } else {
                arr[idx - 1] = arr[idx];
            }

        }
        for (int a : arr) {
            System.out.println(a);
        }

    }
}
