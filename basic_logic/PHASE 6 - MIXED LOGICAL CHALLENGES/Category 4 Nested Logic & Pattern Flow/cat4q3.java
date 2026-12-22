//Print all subarrays of a given array.

public class cat4q3 {

    public static void main(String args[]) {
        int arr[] = {1, 2, 3, 5};
        for (int idx = 0; idx < arr.length; idx++) {
            int i = arr.length;
            if(i > idx){
            while (i != idx) {
                for (int j = idx; j < i; j++) {
                    System.out.print(arr[j]);
                }
                System.out.print("   ");
                i = i - 1;
            }
          System.out.println();
        }
        }
      
    }
}

/*
explanation
first we make the array and then we run the loop and get the array length each time and then we run the loop of while in that we print string for idx and to array length and when mins - 1 in array.length so each round 1 less form there are new array will be start from and we do this  */