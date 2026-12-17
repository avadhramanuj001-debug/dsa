//Find element-wise sum of two arrays (A[i] + B[i]).

public class level4q7 {

    public static void main(String args[]) {
        int arr[] = {45, 46};
        int arr2[] = {12 , 45};
        
        if(arr.length == arr2.length){
        for(int i = 0; i<arr.length; i++){
            System.out.println("the sum of this index " + i + " is this " + (arr[i] + arr2[i]));
        }
    }
    else {
        if(arr.length > arr2.length){
            int min = arr2.length;
            int max = arr.length;
            for(int i = 0; i<min; i++){
            System.out.println("the sum of this index " + i + " is this " + (arr[i] + arr2[i]));}
            for(int i = min; i <max;  i++){
              System.out.println(arr[i]);
            }
        }
        else{
             int min = arr.length;
            int max = arr2.length;
            for(int i = 0; i<min; i++){
            System.out.println("the sum of this index " + i + " is this " + (arr[i] + arr2[i]));}
            for(int i = min; i <max;  i++){
              System.out.println(arr2[i]);
            }
        }
    }
    }
}
/*
explanation
first we take the both arrays then if equals we run the loop form 0 to arr.length and sum the up form element wise for index 0 to index 0 will sum 

and if not then we find which array is longer and which is short whatever is short will run the first loop till the short and then which longer the second loop will run form the min to max and now print the leftovers 

*/