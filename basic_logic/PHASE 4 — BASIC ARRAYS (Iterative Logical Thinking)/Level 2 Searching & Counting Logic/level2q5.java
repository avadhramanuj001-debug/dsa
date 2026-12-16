//Check if all elements in an array are unique

public class level2q5 {

    public static void main(String args[]) {
        int arr[] = {5, 10, 15, 20};
        boolean bool = false;
        for (int i = 0; i < arr.length-1; i++) {
            for(int j = i+1; j<arr.length; j++){
               if(arr[i] == arr[j]) {
                bool  = true;
               }
            }
        }
          if(bool) {System.out.println("not unique ");}
          else System.out.println(" unique ");
    }
}
/*
explanation 
first we make array and bool = false 
then we run the loop form i to arr.length-1 and inside that we have one more loop that goes form j = i+1 to arr.length j++
and then we compare arr[i] = to  all the other elements of that array 

how it work is first outer loop we go one by one elements then inner loop we take that i element and compare with all the other elements of that array if it becomes true that meaning is there a same element so the array is not unique and if it stay false meaning the elements are unique 

 */
