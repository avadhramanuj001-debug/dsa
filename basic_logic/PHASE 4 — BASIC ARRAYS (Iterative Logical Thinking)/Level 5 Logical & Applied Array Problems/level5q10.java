//Print all unique elements (those that occur exactly once)

public class level5q10 {

    public static void main(String args[]) {
        int arr[] = {3, 2, 3, 1, 2, 3};
        int count = 0;
        int arr2[] = new int[arr.length];
        int n = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int idx = 0; idx < arr.length; idx++) {
                if (arr[i] == arr[idx]) {
                    count++;
                }
            }
            arr2[n] = count;
            n++;
            count = 0;
        }
      
        for (int idx = 0; idx < arr.length; idx++) {
              if(arr2[idx] == 1){
                 System.out.println(arr[idx]);
              } 
        }
    }
}
/*
explanation 
the counting is the same as before and the for the printing part if the count of that element is one we print the at element and if not the we did not print the that element and element and there count is store in the same index that why we can do this in one loop only 
 */