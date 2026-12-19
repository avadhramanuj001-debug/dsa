//Print the frequency of each distinct element.

public class level5q9 {
    public static void main(String args[]) {
        int arr[] = {3, 2, 3, 1, 2, 3}; 
        int count = 0;
        int arr2[] = new int[arr.length];
        int n = 0;
    
        for(int i = 0; i<arr.length; i++){
            for (int idx = 0; idx < arr.length; idx++) {
                  if(arr[i] == arr[idx]){
                      count++;
                    }
                }
                arr2[n] = count;
                n++;
                count = 0;
        }
      
       for (int i = 0; i < arr.length; i++) {
            boolean bool = false;
            for (int j = 0; j < i; j++) {
                if(arr[i] == arr[j] ){
                    bool = true;
                    break;
                }    
            }
            if(!bool){
            System.out.println("the array element is this " + arr[i] + " and there count is " + arr2[i]);}
            }
       }
        
  }
/*
explanation
 first we take the array then run the loop to find it count and first we take the first loop that goes form 0 to arr.length and why we do this is we take one element form array and check in there entire array to see how many same element are there if we find we make the count ++ and then after finding we store then in new array in the same position as the there element so there count and element can be print at the same time and then reset the count to 0 

 the for printing also we run the loop and set bool = false and see the elements of that array for print only once we do is we check the before like if we are at the index 4 we check before index 4 is this element already come if yes then we make bool = true and break out the loop 
 and do it if the bool = true we did not print anything and if not the it first time the element is coming so we print the element and their count this for the not print again and again the same element the come more the once 
 */
