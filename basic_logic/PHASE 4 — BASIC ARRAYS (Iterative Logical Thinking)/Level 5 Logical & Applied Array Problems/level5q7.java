//Count how many pairs of elements have a sum equal to a given number k.

public class level5q7 {
    public static void main(String args[]) {
        int arr[] = {2,2,2,2};
        int k = 4;
        int count = 0;
        for (int idx = 0; idx < arr.length; idx++) {
             for(int j = idx+1; j<arr.length; j++){
                int sum = arr[idx] + arr[j];
                if(sum == k){
                    count++;
                }
             }
        }
        System.out.println(count); 
    }
}
/*
explanation
first we take our array and k and count = 0
then run the loop form 0 to arr.length and the second idx+1 to arr.length and then do the sum of arr[i] and arr[j] and the do if it equal to k then we make the count ++ and if not then we did not do that why because we have do that already so that why doing it again will not be good 
 */