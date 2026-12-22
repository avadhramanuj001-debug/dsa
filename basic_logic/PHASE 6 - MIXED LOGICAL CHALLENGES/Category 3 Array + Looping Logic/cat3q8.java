//Find the second largest element in an array.

public class cat3q8 {
    public static void main(String args[]) {
        int arr[] = {1,9,5};
        int max = arr[0];
        int min_max = Integer.MIN_VALUE;
        
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max){
                min_max = max;
                max = arr[i];
            }else if(arr[i] > min_max && arr[i] < max){
                min_max = arr[i];
            }
        }
        System.out.println("the this the second largest element in an array " +min_max);   
    }
}

/*
explanation
first we take array then max and min_max 
then we look at each number and find element which are bigger then out max if find we store that in max and the pervious max value in min_max and we also check the number that are bigger then our min max and smaller the max which does not handle in our if   */