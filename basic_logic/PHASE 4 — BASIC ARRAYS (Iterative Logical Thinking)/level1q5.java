//Find the minimum element in an array.

public class level1q5 {

    public static void main(String args[]) {
        int arr[] = {0, -3, 89, 55};

        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("this the minimum number " + min);
    }

}

/*
explanation 
the same as the max code only difference is now we need min so we find the lower <  */