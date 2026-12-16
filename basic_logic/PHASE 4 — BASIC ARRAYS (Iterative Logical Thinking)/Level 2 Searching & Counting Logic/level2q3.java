//Find the first occurrence of a given number.

import java.util.Scanner;

public class level2q3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {89, 44, 67, 44, 78, 89, 89, 890};
        int n1 = sc.nextInt(); // give element 

        for (int i = 0; i < arr.length; i++) {
            if (n1 == arr[i]) {
                System.out.println("this where the first occurrence of given number happen if index then " + i);
                break;
            }
        }
    }
}
/*
explanation
first we take array then take the number form the user to find the which element we are finding 

then run the loop and if any n1 == arr[i] we print and the break form the loop 
 */
