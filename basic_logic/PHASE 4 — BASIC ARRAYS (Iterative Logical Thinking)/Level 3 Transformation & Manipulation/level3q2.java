//Create a new array containing only even elements

public class level3q2 {
    public static void main(String args[]) {
        int[] arr = {1,2,3};
        int n = 0;
        for (int  one : arr) {
            if(one % 2 == 0){
                n++;
            }
        }

        int [] nin_arr = new int[n];
        int j = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] % 2 == 0){
                nin_arr[j] = arr[i];
                j++;
            }
        }
        for (int idx = 0; idx < nin_arr.length; idx++) {
            System.out.println(nin_arr[idx] );
        }
    }
}

/*
explanation
int[] arr = 1,2,3 and int n = 0;
then we run for each loop in that if element is even we make n ++ 
then we make new array with size of n 
and new variable also j 
then run the for loop form 0 to arr.length  and if the element is even we store  that in nin_arr[j] == arr[i]; j++ 
and then run one more loop from 0 to new array length and print that 
*/