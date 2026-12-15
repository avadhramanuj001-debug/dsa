//Count how many elements are even and odd.

public class level1q7 {
    public static void main(String args[]) {
        int arr[] = {0, -3, 89, 55};
        int odd= 0;
        int even = 0;
        for (int i = 0; i < arr.length; i++) {
           if(arr[i] % 2 == 0 ) even++;
           else odd++;
        }
        System.out.println(" this many even numbers " +even + " and this many odd " +odd);
       
    }
}
/*
explanation 
we take the array and then odd and even as  then variable to count and the run a loop and check all the element of array if even the even++ and if odd odd++ and we print that count at the end  */