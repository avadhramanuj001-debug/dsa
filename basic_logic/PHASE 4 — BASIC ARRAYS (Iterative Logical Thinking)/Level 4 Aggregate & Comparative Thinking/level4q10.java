//Print all elements that appear more than once.

public class level4q10 {
    public static void main(String args[]) {
        int arr[]=  {9,9,9,9,9,99,9,9,9,9,9,9,9,9,9,9};
        int count = 0;
        boolean bool = false;
       for (int i = 0; i < arr.length; i++) {
           for (int j = 0; j < arr.length; j++) {
                  if(arr[i] == arr[j]){
                    count++;
                  }
           }
             bool = false;
            for (int j = 0; j < i; j++){
                if(arr[i] == arr[j]) {bool = true; 
                break;                }
            }
           if(count > 1 && !bool){
            System.out.println(arr[i]);
           }
           count = 0;
       }
        
    }
}
/*
explanation
first make the array and count  
then run the loop form 0 to array length 
then run the second loop also same we do this to find it any array element to check like it check all the other element by if arr[i] == arr[j] and if does make it count so if it appear more then once we know even once we know 
then run loop form 0 to i and check if it appear already if yes the make it bool = true and if it true and count is < 1 we did  not the print and if it count > 1  and false we print 
 */