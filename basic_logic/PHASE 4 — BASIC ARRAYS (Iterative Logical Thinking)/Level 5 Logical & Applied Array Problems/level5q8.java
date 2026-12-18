//Count how many elements are greater than the average of the

public class level5q8 {
    public static void main(String args[]) {
        int arr[] = {12,2,4,566,7,8,9};
        
        int sum = 0;
        for(int a : arr){
         sum = sum + a;
        }
         double avg = (double)sum/arr.length;   

          int count = 0;
        for (int idx = 0; idx < arr.length; idx++) {
              if(arr[idx] > avg){
                count++;
             }
        }
        System.out.println(count); 
    }
}
/*
explanation
first  we take the array 
then the sum which 0 for now 
the we run the loop and get total sum of all the elements in the array then we use double avg so it get a proper avg and then run the run loop to see how many element are > avg if it is the we count ++ that all */