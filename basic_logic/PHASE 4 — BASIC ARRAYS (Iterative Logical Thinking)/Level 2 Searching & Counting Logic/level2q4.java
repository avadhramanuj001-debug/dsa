//Find the last occurrence of a given number.

import java.util.Scanner;

public class level2q4 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {89, 44, 67, 44, 78, 89, 89, 890};
        int n1 = sc.nextInt(); // give element 
        int oc = 0;
        boolean bool = false;
        for (int i = 0; i < arr.length; i++) {
            if (n1 == arr[i]) {
                oc = i;
                bool = true;
            }
        }
        if (bool) {
            System.out.println("this is the last occurrence of given number at this index " + oc); 
        }else {
            System.out.println(" it not present in the array at all ");
        }

    }
}

/*
explanation 
we made the array and then take the given element then we search array and find that element if any time it occurrence 
then one more oc to take the index and bool as well then we search array and where we find we take that array index and store in oc and make bool = true then after the loop we if(bool) the print the at this index the element as the last time seen and else the element is not present in arrat at all    */