//Check if an array is sorted (ascending or descending).

public class cat4q4 {

    public static void main(String args[]) {
        int n1[] = {5,4,3,2,1,5};
        if(n1.length <= 1){
            System.out.println("it sorted in which way you want to take it ascending and descending ");
        }
        else if (ascending(n1)) {
            System.out.println("ascending order");
        } else if (descending(n1)) {
            System.out.println("descending");
        } else {
            System.out.println("it not ascending or descending order ");
        }
    }

    private static boolean ascending(int[] n) {
        int arr[] = n;
        boolean bool = false;
        for (int idx = 0; idx < arr.length; idx++) {
            if (idx != arr.length-1) {
                if (arr[idx] <= arr[idx + 1]) {
                    bool = true;
                } else {
                    return false;
                }
            }
        }
        return bool;
    }

    private static boolean descending(int[] n) {
        int arr[] = n;
        boolean bool = false;
        for (int idx = 0; idx < arr.length; idx++) {
            if (idx != arr.length-1) {
                if (arr[idx] >= arr[idx + 1]) {
                    bool = true;
                } else {
                    return false;
                }
            }
        }
        return bool;

    }
}

/*
explanation
first we take the string then for ascending order we call the function each element should smaller or equal to next element then it's ascending and for descending order we should take the look  element if element is bigger then next element the it's descending if nto the ony descending 
  */