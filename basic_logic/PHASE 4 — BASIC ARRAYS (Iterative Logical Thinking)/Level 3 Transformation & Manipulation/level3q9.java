//Swap alternate elements (1st ↔ 2nd, 3rd ↔ 4th, etc.)

public class level3q9 {
    public static void main(String args[]) {
        int arr[] = {1,2,3,4,5};
        for (int i = 0; i <arr.length-1; i++) {
            if(i % 2 == 0){ 
            int temp = arr[i];
             arr[i] = arr[i+1];
             arr[i+1] = temp;
            }   
        }
        for(int one: arr){
            System.out.println(one);
        }
    }
}
/*
explanation
first we make the array then we run the loop and only change when the i is even and the reason is this we need to swap only alternate elements so that why only 1 pair should change only once and it happen when i is even 0, 2,4 this where we will have alternate elements as well that why 

*/