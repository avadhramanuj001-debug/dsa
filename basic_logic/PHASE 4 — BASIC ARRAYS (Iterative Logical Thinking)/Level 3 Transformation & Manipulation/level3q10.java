//10. Copy one array to another manually.

public class level3q10 {
    public static void main(String args[]) {
       int arr[] = {1,2,3,4,5};
       int arr2[] = new int[arr.length];
        
       for (int i = 0; i < arr.length; i++) arr2[i] = arr[i];
       for (int i = 0; i < arr2.length; i++) System.out.println(arr2[i]);

    }
}
/*
explanation
we take the first array and use there array.length  to make new array
then run loop form 0 to array.length and copy all the value from first array into the second one 
and the print the second array */