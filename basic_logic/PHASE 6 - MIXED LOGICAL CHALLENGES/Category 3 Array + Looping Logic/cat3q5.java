//Shift all zeros to the end of the array.

public class cat3q5 {

    public static void main(String args[]) {
        int arr[] = {1,2,3,4,45,5,6,7,8,9,0,8,8,99};
        int n = arr.length - 1;
        for (int idx = 0; idx <= n; idx++) {
            if (arr[idx] == 0) {
                if (arr[n] == 0) {
                    while (arr[n] == 0) {
                        if (n == 0) {
                            break;
                        } else {
                            n--;
                        }
                    }
                } 
                if(idx < n){
                    int temp = arr[idx];
                    arr[idx] = arr[n];
                    arr[n] = temp;
                    n--;
                }
            }
        }
        for (int i : arr) {
            System.out.println(i);
        }
    }

}
/*
explanation
first we take the array and then check if it 0 or not if its zero then we check if n = 0 or not if n == 0 then we go till where arr[0] is not == 0 and in that if n == 0 then break and if not the n--;  and when we find that number where arr[n] is not zero then we see if idx < n or not if it's then we swap and if not the we do and then print the array 

and our loop run's till n only why is that and why n only because n = length -1 so if at n = 0 we did not change it we move so in this we have two pointer like left and right so think like we swap only zero numbers no non zero number so pointer move and if pointer pass another  that meaning is the we have cover the entire array and did what we want now we need to stop 

*/