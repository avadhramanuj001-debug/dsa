//Check if two strings are anagrams (without using collections)
import java.util.Arrays;
import java.util.Scanner;

public class cat2q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = sc.nextLine();
        String  n2 = sc.nextLine();
       
        if(n1.length() == n2.length()){
           char arr1[] = new char[n1.length()];
           char arr2[] = new char[n2.length()];
           for (int idx = 0; idx < n1.length(); idx++) {
                    arr1[idx] =  n1.charAt(idx); 
           }
           for (int idx = 0; idx < n2.length(); idx++) {
                    arr2[idx] =  n2.charAt(idx); 
           }

           Arrays.sort(arr1);
           Arrays.sort(arr2);
           if(Arrays.equals(arr1, arr2)){
            System.out.println("the strings are anagrams");
           }else {
            System.out.println("not anagrams ");
           }

        }else {
            System.out.println("the length is not same so they are not the anagrams ");
        }
        
    }
}
/*
explanation
first we see if both length is equal or not if not then it can be anagrams then if there are same length then we take the each character and store it in array then sort and then compare it if same they are string are anagrams if not then they can 't be anagrams 
*/