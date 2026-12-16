//Rotate an array by one position to the right.

public class level3q8 {
    public static void main(String args[]) {
        int arr[] = {1,2,3};
        int temp = arr[arr.length-1];
        for (int idx = arr.length-1; idx>0; idx--) {
            //arr[idx] = arr[idx+1];
           // arr[idx+1] = arr[idx];
           // arr[idx-1] = arr[idx];
            arr[idx] = arr[idx-1];
        }
        arr[0] = temp;
        for (int  one : arr) {
            System.out.println(one);
        }
        
    }
}
/*
explanation
first we make the array 
then we store the last element into the temp 
then we run the for loop from last element to the front and first position is un touched and mins the idx so it goes form last index to the first index  and so we are moving back wards so the question to the right side so in backward right will be all element move one step back last element becomes second last like that 
and the the last element will be missing because of this and we have stored it so we use that and add that into the first one   */