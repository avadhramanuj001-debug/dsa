//Find the sum of even elements only.

public class level2q6 {
    public static void main(String args[]) {
     int arr[] = {22 , 45, 67, 90, 56,67,54,32,12};
     int sum = 0;
     for (int idx = 0; idx < arr.length; idx++) {
         if(arr[idx] % 2 == 0) sum = sum + arr[idx];}
     System.out.println(sum);
    }
}
/*
explanation 
we take array then sum = 0 and then in loop we check all element if any element % 2 == 0 that will be even then we take sum = sum(0) + arr[idx] meaning that number is plus that and get the sum 
and the after loop we print the sum */