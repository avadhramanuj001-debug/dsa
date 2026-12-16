//Replace all even numbers with 1 and all odd with 0

public class level3q4 {
    public static void main(String args[]) {
         int arr[] = {4, 85, 9, -9, 85, 22, -80};
        for (int idx = 0; idx < arr.length; idx++) {
            if (arr[idx] % 2 == 0) {
                arr[idx] = 1;
            } else {
                arr[idx] = 0;
            }
            System.out.println(arr[idx]);
        }
    }

}
/*
explanation
we make the one array 
and then run the loop form 0 to arr.length idx ++
if(arr[idx] % 2 == 0) if that then we make the element 1  and else we make the element 0 
and after that we print that arrays  */