//Swap the first and last elements of the array
public class level3q5 {
    public static void main(String args[]) {
      int arr[] = {12,23,4, 56,7,67,88,99};
      int temp = arr[0];   
      arr[0] = arr[arr.length-1];
      arr[arr.length-1] = temp;

     for (int one : arr) {
          System.out.println(one);
      }
        
    }
}
/*
explanation
we make the array then use temp in that we store the first element 
and then in arr[0] = we store the last element in the first 
and then our temp that has the first element we store that into the last element place 
and print the array  */