//Find the second largest element in an array.

public class level5q3 {

    public static void main(String args[]) {
        int arr[] = {-12, -56, -96};
     
        if (arr.length > 1) {
            while(!check_ass(arr)){
               arr = ascending(arr, 0);
            }
            System.out.println("this is the second largest element  " + arr[arr.length - 2]);
        } else {
            System.out.println(" this is array as only one or none element inside so");
        }
    }

    public static int[] ascending(int[] arr, int temp) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] <= arr[i + 1]) {
                continue;
            } else {
                temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
        }
        return arr;
    }

    public static boolean check_ass(int[] arr) {
        boolean bool = false;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] <= arr[i + 1]) {
                bool = true;
            } else {
                bool = false;
                break;
            }
        }
        return bool;
    }
}

/*
explanation
first we make the array 
then we check the length should be Greater then 1 if it is first if it is ASCENDING order if not then we will run the loop for checking we use the function in that we check if all the element are in ascending order or not if not the we return false we do this by our ascending question form there we take this
then if it not the we run the second function 
in that we run the loop form 0 to arr.length and swap the element if they are bigger then there neighbors we swap the place and give it back the array 
then check again do again till we find the ascending array

then we check the second last pos and we print because that will be our second largest element 
 */