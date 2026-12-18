//Create a frequency array of numbers (count occurrence of each number)

public class level4q9 {
    public static void main(String args[]) {
        int arr[] = {12,33,44,55,66,77,12,99};
        int arr2[] = new int[arr.length]; 
        int count = 0; int n = 0;
      
        for(int i=0; i<arr.length; i++){
             for(int j =0; j<arr.length; j++){
                 if(arr[i] == arr[j]){
                    count++;
                 }
             }
             arr2[n] = count;
             count = 0;
             n++;
        }
        for(int i= 0; i<arr.length; i++){
            boolean bool = false;
            for (int j = 0; j < i; j++){
                if(arr[i] == arr[j]) {bool = true; 
                break;                }
            }
            if(!bool) System.out.println(arr[i] +" and their count " + arr2[i]);
        }
    }
}
/*
explanation
make one array and one more for storing  the frequency 
make count and int n 
run the loop and  then run one more loop that check the arr element into there self where are the same if it same then count++ if not then only 
and then take the count and store in array 
make the count = 0 and n++ that is for the array2 index 
then run one more loop 
in that make the bool = false 
then the second loop run till the i meaning the pos and it do is it search the number in past element if it come already it will make bool = true and break and then if it true will not print and it not then we will print  
 */