//Replace every negative number with 0

public class level3q3 {
    public static void main(String args[]) {
       int arr[] = {4, 85 , 9, -9 ,85, 22 , -80};
       for (int idx = 0; idx < arr.length; idx++) {
           if(arr[idx] < 0){
            arr[idx] = 0;
           }   }
           for (int idx = 0; idx < arr.length; idx++) {
           System.out.println( arr[idx]);
           }  
    }
}
/*
explanation
we make array 
then run the loop and change all the array element where element is < 0 we make them 0 
and then make one more loop so to print that arrays  */